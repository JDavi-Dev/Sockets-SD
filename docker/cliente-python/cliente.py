import socket
import os

# Pegar configurações do ambiente Docker
HOST = os.environ.get('HOST', '127.0.0.1')
PORT = int(os.environ.get('PORT', 5000))

def cliente():
    print(f"Tentando conectar ao servidor {HOST}:{PORT}")
    
    s = None
    try:
        s = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
        s.connect((HOST, PORT))
        print(f"Conectado ao servidor {HOST}:{PORT}")
        
        while True:
            msg = input("Digite comando (TIME, DATE, UPPER texto, REVERSE texto ou sair): ")
            
            if msg.lower() == "sair":
                break
            
            s.sendall((msg + "\n").encode())
            
            data = s.recv(1024).decode()
            print("Resposta:", data)
            
    except Exception as e:
        print(f"Erro ao conectar ou comunicar: {e}")
    finally:
        if s:
            s.close()
            print("Conexão encerrada")

if __name__ == "__main__":
    cliente()