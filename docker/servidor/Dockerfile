FROM eclipse-temurin:17.0.18_8-jre-alpine

WORKDIR /app

# Copiar arquivos Java
COPY sd/ ./sd/

# Expor a porta do servidor
EXPOSE 5000

# Comando para executar o servidor
CMD ["java", "sd.Servidor"]