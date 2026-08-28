## Chat application

1 REST API: AuthController (/api/v1/auth)

	POST /register: Регистрация нового пользователя. +
	POST /login: Авторизация и получение JWT-токена. +

2 REST API: UserController (/api/v1/users)

	GET /me: Получение профиля текущего пользователя.
	PUT /me: Обновление данных (аватар, имя).

3 REST API: ChatController (/api/v1/chats)

    GET  /- Список всех активных чатов пользователя +
    GET  /{chatId} - чат с участником (только участник) +
    POST /direct - Создание нового чата +
    POST /group - Создание групового чата todo
    POST /{chatId}/members - добавить участника (только Group, только ADMIN) todo
	DELETE /{chatId}: Удаление чата или выход из группы. todo

4 REST API: Сообщения и История (/api/v1/chats/{chatId}/messages)

    GET /?page=0&size=20: Пагинация истории сообщений (важно для экономии памяти). +
    POST /{messageId}/read: Отметка сообщения как «прочитано». todo
    POST отправить json сообщения +
    DELETE /{messageId}: Удаление сообщения для всех или только для себя. todo