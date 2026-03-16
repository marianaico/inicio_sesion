package services;

import android.media.session.MediaSession;

public class sesionService {
    public tokenModel iniciarSesion(InicioDeSesionModel inicioDeSesionModel){
        if (inicioDeSesionModel.getUsuario().equals("mariana.belem12.91@gmail.com")&& inicioDeSesionModel.getContrasena().equals("123456")){
            TokenModel tokenModel = new TokenModel("Token", new Date());
            return tokenModel;
        }
        return null;
    }
}
