# Проверка API

После запуска из README проверьте склад напрямую.

```sh
curl -i 'http://localhost:8081/products'
curl -i 'http://localhost:8081/stock/p1?quantity=1'
curl -i 'http://localhost:8081/stock/p1?quantity=0'
curl -i 'http://localhost:8081/stock/unknown?quantity=1'
```

В каталоге четыре товара. Остаток p1 равен 10. Последние два запроса возвращают 400 и 404.

## Заказы и каталог

```sh
for protocol in rest grpc; do
  curl -i "http://localhost:8080/catalog?protocol=$protocol"
  for product in p1 p3 unknown; do
    curl -i "http://localhost:8080/orders?protocol=$protocol" \
      -H 'Content-Type: application/json' \
      -d "{\"productId\":\"$product\",\"quantity\":1}"
  done
done
```

Оба варианта возвращают одинаковый каталог. Для p1 ожидается 201 и CONFIRMED, для p3 ожидается 201 и REJECTED, для unknown ожидается 404. Неверный протокол или неположительное количество дают 400.

## Сравнение

```sh
curl 'http://localhost:8080/benchmark?protocol=rest&requests=1000'
curl 'http://localhost:8080/benchmark?protocol=grpc&requests=1000'
```

Диапазон requests от 1 до 10 000, по умолчанию 1000. Выполняйте запросы последовательно. Подробности в [методике](rest-vs-grpc.md).

## Прямой gRPC через grpcurl

При установленном grpcurl из корня проекта можно проверить оба RPC без сервиса заказов.

```sh
grpcurl -plaintext -import-path proto/src/main/proto -proto stock.proto \
  -d '{"productId":"p1","quantity":1}' localhost:9090 stock.v1.StockService/CheckStock
grpcurl -plaintext -import-path proto/src/main/proto -proto catalog.proto \
  -d '{}' localhost:9090 catalog.v1.CatalogService/ListProducts
```
