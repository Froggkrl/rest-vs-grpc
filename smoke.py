"""Проверка двух запущенных сервисов. Зависимости только из Python 3."""
import json
import os
from urllib.error import HTTPError
from urllib.request import Request, urlopen


inventory = "http://127.0.0.1:" + os.getenv("INVENTORY_PORT", "8081")
orders = "http://127.0.0.1:" + os.getenv("ORDER_PORT", "8080")


def call(path, body=None, status=200):
    req = Request(path,
                  data=json.dumps(body).encode() if body else None,
                  headers={"Content-Type": "application/json"})
    try:
        response = urlopen(req, timeout=60)
    except HTTPError as error:
        response = error
    with response:
        result = json.load(response)
        assert response.status == status, (path, response.status, result)
        return result


with urlopen(orders + "/", timeout=10) as page:
    assert b"Protocol Lab" in page.read()

products = call(inventory + "/products")
assert len(products) == 4
assert call(inventory + "/stock/p1?quantity=10")["available"]
call(inventory + "/stock/p1?quantity=0", status=400)
call(inventory + "/stock/unknown?quantity=1", status=404)
call(orders + "/catalog?protocol=other", status=400)
for protocol in ("rest", "grpc"):
    assert call(orders + "/catalog?protocol=" + protocol) == products
    order = orders + "/orders?protocol=" + protocol
    for quantity, expected in [(1, "CONFIRMED"), (11, "REJECTED")]:
        result = call(order, {"productId": "p1", "quantity": quantity}, 201)
        assert result["status"] == expected
    call(order, {"productId": "unknown", "quantity": 1}, 404)
    call(order, {"productId": "p1", "quantity": -1}, 400)
    bench = orders + "/benchmark?protocol=" + protocol + "&requests="
    for invalid in ("0", "10001"):
        call(bench + invalid, status=400)
    metrics = call(bench + "1000")
    assert metrics["requests"] == 1000 and metrics["payloadBytes"] > 0
    print(metrics)
print("OK")
