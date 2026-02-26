local key = KEYS[1]
local limit = tonumber(ARGV[1])
local window = tonumber(ARGV[2])

-- 1. Incrementa o contador (Se não existir, cria como 0 e vira 1)
local current = redis.call('INCR', key)

-- 2. Se for a primeira vez (current == 1), define o tempo de expiração (TTL)
if current == 1 then
    redis.call('EXPIRE', key, window)
end

-- 3. Verifica se passou do limite
if current > limit then
    return 0 -- BLOQUEADO (False)
else
    return 1 -- PERMITIDO (True)
end