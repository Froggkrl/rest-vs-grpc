# Архитектура

Панель в браузере обращается к order-service по HTTP. Сервис выбирает адаптер по параметру протокола. Обе ветки проверки остатков используют один и тот же склад.

```mermaid
flowchart LR
    subgraph O[order-service]
        A[POST /orders] --> B[CreateOrderService]
        B --> R[(OrderRepository)]
        B --> G[StockGateway]
        C[GET /benchmark] --> D[RunBenchmarkService] --> G
        E[GET /catalog] --> F[GetCatalogService] --> H[CatalogGateway]
    end
    subgraph I[inventory-service]
        S[CheckStockService] --> M[(InMemoryProductStore)]
        L[ListProductsService] --> M
    end
    G -->|GET /stock или CheckStock| S
    H -->|GET /products или ListProducts| L
```

Модуль proto задаёт оба RPC. Gradle генерирует сообщения, клиентские заглушки и базовые классы серверов. Сервисы зависят от proto и запускаются отдельными JVM.

В каждом сервисе код разделён по функциям. Внутри функции слой adapter переводит HTTP или gRPC в вызовы application. Сценарии application используют модели domain и интерфейсы репозиториев и клиентов. Эти два внутренних слоя не импортируют Spring или gRPC. Конфигурация Spring связывает реализации с интерфейсами.

Склад читает неизменяемый список через StockRepository и CatalogRepository. Сервер gRPC запускается и останавливается вместе с контекстом Spring. Сервис заказов переиспользует HTTP-клиент и канал gRPC. Адреса задают INVENTORY_REST_URL и INVENTORY_GRPC_ADDRESS.

Заказ получает UUID и сохраняется в ConcurrentHashMap после успешного ответа склада, включая отказ из-за нехватки товара. При ошибке транспорта заказ не сохраняется. Бенчмарк обращается прямо к StockGateway и не создаёт заказов.
