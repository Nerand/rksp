Этот репозиторий содержит лабораторные работы по дисциплине РКСП.
Проекты выполнены на Java 17 с использованием Spring Boot, Maven и Docker.
В репозитории собраны лабораторные работы 1-4, каждая в своей папке.

Общая структура репозитория

lab1 - лабораторная работа 1
lab2 - лабораторная работа 2
lab3 - лабораторная работа 3
lab4 - лабораторная работа 4

Краткое описание лабораторных работ

Лабораторная работа 1

В первой лабораторной работе создан базовый Spring Boot сервис.
Настроено подключение к PostgreSQL.
Для управления схемой базы данных используется Liquibase.
Также подключен Swagger для просмотра и тестирования API.

Что реализовано:

* Spring Boot приложение на Java 17
* PostgreSQL в Docker
* Liquibase migrations
* Swagger UI
* создание схемы и таблицы student
* добавление записи через script2.sql при запуске сервиса

Папка:
lab1

Лабораторная работа 2

Во второй лабораторной работе реализована простая микросервисная архитектура из двух сервисов:

* data-service
* gate-service

data-service работает с PostgreSQL и хранит данные о студентах.
gate-service выступает как внешний шлюз и перенаправляет запросы во внутренний data-service.

Что реализовано:

* OpenAPI контракт для data-service
* OpenAPI контракт для gate-service
* генерация кода по OpenAPI
* сохранение студента в PostgreSQL
* получение студента по id
* проксирование запросов через gate-service

Папка:
lab2

Сервисы:
lab2/yakunin-data-service
lab2/yakunin-gate-service

Лабораторная работа 3

В третьей лабораторной работе реализована распределенная микросервисная система с PostgreSQL, ClickHouse и планировщиком.
Система состоит из трех сервисов:

* data-service
* report-service
* schedule-service

data-service читает события UserEvent из PostgreSQL.
report-service сохраняет события в ClickHouse и отдает агрегированную статистику.
schedule-service забирает события из data-service и передает их в report-service.

Что реализовано:

* PostgreSQL для хранения исходных событий
* ClickHouse для аналитического хранения
* data-service с GET /events
* report-service с POST /report/events и GET /report/stats
* schedule-service с автоматическим и ручным запуском переноса событий
* перенос данных из PostgreSQL в ClickHouse через REST-взаимодействие сервисов

Папка:
lab3

Сервисы:
lab3/yakunin-l3-data-service
lab3/yakunin-l3-report-service
lab3/yakunin-l3-schedule-service

Лабораторная работа 4

В четвертой лабораторной работе реализован обмен сообщениями между микросервисами через RabbitMQ.
Система состоит из двух сервисов:

* producer-service
* consumer-service

producer-service принимает HTTP-запрос и отправляет сообщение в RabbitMQ.
consumer-service слушает очередь RabbitMQ и сохраняет полученные сообщения в PostgreSQL.

Что реализовано:

* RabbitMQ в Docker
* PostgreSQL в Docker
* producer-service с REST endpoint для отправки сообщений
* consumer-service с RabbitListener
* сохранение сообщений в PostgreSQL
* просмотр сохраненных сообщений через REST endpoint consumer-service

Папка:
lab4

Сервисы:
lab4/yakunin-l4-producer-service
lab4/yakunin-l4-consumer-service

Технологии

Во всех лабораторных работах используются следующие технологии:

* Java 17
* Spring Boot
* Maven
* Docker
* PostgreSQL
* Liquibase
* Swagger / OpenAPI

Дополнительно:

* ClickHouse в лабораторной работе 3
* RabbitMQ в лабораторной работе 4

Требования для запуска

Для работы нужны:

* Java 17
* Maven Wrapper, он уже лежит внутри каждого сервиса
* Docker Desktop
* Git

Как запускать проекты

Важно:
каждая лабораторная работа запускается отдельно.
Перед запуском рекомендуется остановить контейнеры и сервисы из других лабораторных работ, если они используют те же порты.

Как запускать лабораторную работу 1

Перейти в папку проекта:
cd lab1

Поднять PostgreSQL:
docker compose up -d

Запустить приложение:
./mvnw spring-boot:run

После запуска сервис доступен на:
http://localhost:8080

Swagger:
http://localhost:8080/swagger-ui/index.html
или
http://localhost:8080/swagger-ui.html

Как запускать лабораторную работу 2

Сначала запустить data-service.

Перейти в папку:
cd lab2/yakunin-data-service

При необходимости поднять PostgreSQL.
Если compose не используется отдельно в этой папке, можно использовать уже запущенный PostgreSQL на 5432.

Запустить сервис:
./mvnw spring-boot:run

data-service доступен на:
http://localhost:8083

Swagger data-service:
http://localhost:8083/swagger-ui/index.html
или
http://localhost:8083/swagger-ui.html

Потом в новом терминале запустить gate-service:

cd lab2/yakunin-gate-service
./mvnw spring-boot:run

gate-service доступен на:
http://localhost:8080

Swagger gate-service:
http://localhost:8080/swagger-ui/index.html
или
http://localhost:8080/swagger-ui.html

Как запускать лабораторную работу 3

Сначала data-service.

Перейти в папку:
cd lab3/yakunin-l3-data-service

Поднять PostgreSQL и ClickHouse:
docker compose up -d

Запустить data-service:
./mvnw spring-boot:run

data-service доступен на:
http://localhost:8083

Потом в новом терминале report-service:

cd lab3/yakunin-l3-report-service
./mvnw spring-boot:run

report-service доступен на:
http://localhost:8084

Потом в новом терминале schedule-service:

cd lab3/yakunin-l3-schedule-service
./mvnw spring-boot:run

schedule-service доступен на:
http://localhost:8085

Основные endpoints:
data-service:
GET http://localhost:8083/events

report-service:
POST http://localhost:8084/report/events
GET http://localhost:8084/report/stats

schedule-service:
POST http://localhost:8085/scheduler/run

Как запускать лабораторную работу 4

Сначала producer-service.

Перейти в папку:
cd lab4/yakunin-l4-producer-service

Поднять PostgreSQL и RabbitMQ:
docker compose up -d

Запустить producer-service:
./mvnw spring-boot:run

producer-service доступен на:
http://localhost:8081

Потом в новом терминале consumer-service:

cd lab4/yakunin-l4-consumer-service
./mvnw spring-boot:run

consumer-service доступен на:
http://localhost:8082

RabbitMQ UI:
http://localhost:15672

Логин и пароль RabbitMQ:
guest
guest

Основные endpoints:
producer-service:
POST http://localhost:8081/api/producer/students

consumer-service:
GET http://localhost:8082/api/consumer/students

Краткое описание сервисов

lab1 service

Обычный базовый Spring Boot сервис с подключением к PostgreSQL.
Используется для отработки настройки окружения, Liquibase и Swagger.

lab2 data-service

Внутренний сервис для работы с данными студентов.
Сохраняет студентов в PostgreSQL и отдает их по API.

lab2 gate-service

Внешний шлюз.
Принимает клиентские запросы и перенаправляет их в data-service.

lab3 data-service

Сервис чтения событий UserEvent из PostgreSQL.

lab3 report-service

Сервис аналитики.
Получает события, сохраняет их в ClickHouse и возвращает статистику.

lab3 schedule-service

Планировщик.
Забирает события из data-service и отправляет их в report-service.

lab4 producer-service

REST сервис, который публикует сообщения в RabbitMQ.

lab4 consumer-service

Сервис-подписчик.
Читает сообщения из RabbitMQ и сохраняет их в PostgreSQL.

Особенности репозитория

Все лабораторные работы находятся в одном репозитории.
Каждая лабораторная работа состоит из одного или нескольких отдельных Spring Boot приложений.
Каждое приложение запускается независимо.
Внутри сервисов используется Maven Wrapper, поэтому отдельная установка Maven не требуется.

Примечание по портам

Во время запуска используются следующие основные порты:

* 8080 - gate-service из ЛР2
* 8081 - producer-service из ЛР4
* 8082 - consumer-service из ЛР4
* 8083 - data-service из ЛР2 и ЛР3
* 8084 - report-service из ЛР3
* 8085 - schedule-service из ЛР3
* 5432 - PostgreSQL
* 5672 - RabbitMQ
* 15672 - RabbitMQ UI
* 8123 - ClickHouse HTTP
* 9000 - ClickHouse native

Если какой-то порт занят, нужно остановить предыдущий сервис или контейнер, который его использует.

Если сервис был запущен и терминал потерян, можно найти процесс по порту и завершить его командой lsof -i :ПОРТ, а затем kill -9 PID.

Например, для остановки сервиса на 8081 можно выполнить lsof -i :8081, после чего kill -9 PID.

Для Docker-контейнеров сначала можно посмотреть список активных контейнеров командой docker ps.

Остановить конкретный контейнер можно командой docker stop ИМЯ_КОНТЕЙНЕРА, а удалить его командой docker rm ИМЯ_КОНТЕЙНЕРА.

Если сервисы поднимались через docker compose, то из папки проекта их можно остановить командой docker compose down.

Если нужно остановить контейнеры и одновременно удалить связанные тома, используется docker compose down -v.

Например, для полной остановки инфраструктуры лабораторной работы нужно перейти в папку соответствующего сервиса с docker-compose.yaml и выполнить docker compose down или docker compose down -v.

Если нужно проверить, какой процесс занимает порт, можно использовать lsof -i :8080, lsof -i :8081, lsof -i :8082 и так далее в зависимости от сервиса.

Если порт уже занят, а сервис не запускается, обычно помогает завершить старый процесс через kill -9 $(lsof -t -i :ПОРТ).
