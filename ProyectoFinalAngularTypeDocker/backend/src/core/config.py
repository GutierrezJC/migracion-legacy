from pydantic_settings import BaseSettings

        
class Settings(BaseSettings):
    db_host: str = "192.168.0.10"
    db_port: int = 3306
    db_name: str = "inversiones_caribe"
    db_user: str = "root"
    db_password: str = ""
    secret_key: str = ""
    algorithm: str = "HS256"
    access_token_expire_minutes: int = 30

    class Config:
        env_file = ".env"


settings = Settings()
