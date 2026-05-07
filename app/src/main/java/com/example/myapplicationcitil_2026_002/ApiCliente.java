package com.example.myapplicationcitil_2026_002;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.security.PublicKey;
import java.util.List;
import okhttp3.*;

public class ApiCliente {

    private static final String BASE_URL = "https://webapplication1-cy9n.onrender.com/api/Users";
    private static final OkHttpClient client = new OkHttpClient();
    private static final Gson gson = new Gson();
    private static final MediaType JSON = MediaType.parse("application/json");

    // invocación de los métodos CRUD de la API
    public static List<User> getUsers() throws Exception{
        Request request = new Request.Builder()
                .url(BASE_URL)
                .build();

        Response response = client.newCall(request).execute();
        String json = response.body().toString();

        return gson.fromJson( json, new TypeToken<List<User>>(){}.getType());
    }

    public static User getUser(int id) throws Exception{
        final User[] result = {null};
        Thread t = new Thread( () -> {
            try
            {
                Request request= new Request.Builder()
                        .url(BASE_URL + "/" + id)
                        .build();
                Response response = client.newCall(request).execute();
                String json = response.body().string();
                result[0] = gson.fromJson(json, User.class);
            }
            catch (Exception e)
            {
                e.printStackTrace();
            }
        });

        t.start();
        try{ t.join(); } catch (Exception e) { e.printStackTrace();}
        return result[0];
    }

    public static User createUser(User user) throws Exception{
        final User[] result = {null};
        Thread t = new Thread( () -> {
            try{
                Request request = new Request.Builder()
                        .url(BASE_URL)
                        .post( RequestBody.create(
                                gson.toJson(user), JSON
                        ))
                        .build();
                Response response = client.newCall(request).execute();
                String json = response.body().string();
                result[0] = gson.fromJson(json, User.class);
            }
            catch (Exception e)
            {
                e.printStackTrace();
            }
        });
        t.start();
        try { t.join(); } catch (Exception e) { e.printStackTrace(); }
        return result[0];
    }

    public static User updateUser(int id, User user) throws Exception {
        final User[] result = {null};
        Thread t = new Thread( () -> {
            try{
                Request request = new Request.Builder()
                        .url(BASE_URL + "/" + id)
                        .put( RequestBody.create(
                                gson.toJson(user), JSON
                        ))
                        .build();
                Response response = client.newCall(request).execute();
                String json = response.body().string();
                result[0] = gson.fromJson(json, User.class);
            }
            catch (Exception e)
            {
                e.printStackTrace();
            }
        });
        t.start();
        try{ t.join(); } catch (Exception e) {e.printStackTrace();}
        return result[0];
    }

    public static void deleteUser(int id) throws Exception {
        Thread t = new Thread( ()-> {
            try
            {
                Request request = new Request.Builder()
                        .url(BASE_URL + "/" + id)
                        .delete()
                        .build();
                client.newCall(request).execute();
            }
            catch (Exception e)
            {
                e.printStackTrace();
            }
        });
        t.start();
        try{ t.join(); } catch (Exception e) {e.printStackTrace();}
    }
}
