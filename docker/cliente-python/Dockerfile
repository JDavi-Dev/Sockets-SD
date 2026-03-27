FROM python:3.9-alpine

WORKDIR /app

# Copiar script Python
COPY cliente.py .

# Tornar o script executável
RUN chmod +x cliente.py

# Comando interativo para o cliente
CMD ["python", "-u", "cliente.py"]