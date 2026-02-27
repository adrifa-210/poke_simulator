import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;

public class Pokeapi {
    final private static HttpClient client = HttpClient.newHttpClient();
    private static HttpRequest request;
    private static HttpResponse<String> response;

    public static JsonObject fetchDataForPokemon(String NameOrId){
        try {
            request = HttpRequest.newBuilder()
                    .uri(URI.create("https://pokeapi.co/api/v2/pokemon/" + NameOrId.toLowerCase()))
                    .build();

            response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                return JsonParser.parseString(response.body()).getAsJsonObject();
            } else {
                return null;
            }
        } catch (Exception e){
            return null;
        }
    }

    // Devuelve un diccionario con todas las stats de ese pokemon
    public static HashMap<String, Double> getBaseStats(String NameOrId) {
        HashMap<String, Double> pokemonData = new HashMap<>();
        try {
            JsonArray stats = fetchDataForPokemon(NameOrId).getAsJsonArray("stats");

            // La PokeAPI devuelve los stats en un orden específico, pero es mejor buscarlos por nombre:
            for (int i = 0; i < stats.size(); i++) {
                JsonObject stat = stats.get(i).getAsJsonObject();
                String nombreStat = stat.get("stat").getAsJsonObject().get("name").getAsString();
                double valor = stat.get("base_stat").getAsInt();
                switch (nombreStat) {
                    case "hp":
                        pokemonData.put("hp", valor);
                        break;
                    case "attack":
                        pokemonData.put("attack", valor);
                        break;
                    case "defense":
                        pokemonData.put("defense", valor);
                        break;
                    case "special-attack":
                        pokemonData.put("specialAttack", valor);
                        break;
                    case "special-defense":
                        pokemonData.put("specialDefense", valor);
                        break;
                    case "speed":
                        pokemonData.put("speed", valor);
                }
            }
            return pokemonData;

        } catch (Exception e) {
            System.out.println("Error de conexión: " + e.getMessage());
            return null;
        }
    }
    public static String[] getTypes(String NameOrId){
        try {
            // Usamos el nombre del objeto para buscar en la API
                JsonArray types = fetchDataForPokemon(NameOrId).getAsJsonArray("types");
                String[] typesArr = new String[types.size()];
                for (int i = 0; i < types.size(); i++) {
                    typesArr[i] = types.get(i).getAsJsonObject().get("type").getAsJsonObject().get("name").getAsString();
                }
                return typesArr;
        } catch (Exception e) {
            System.out.println("Error de conexión: " + e.getMessage());
            return null;
        }
    }

    public static String getPokedexNum(String NameOrId){
        return String.valueOf(fetchDataForPokemon(NameOrId).get("weight").getAsDouble()/10); // Dividimos entre 10 para tenerlo en Kg
    }

    public static int  getWeight(String NameOrId){
        return fetchDataForPokemon(NameOrId).get("id").getAsInt();
    }

    public static String getName(String NameOrId){
        try {
            return fetchDataForPokemon(NameOrId).getAsJsonArray("forms").get(0).getAsJsonObject().get("name").getAsString();
        } catch (Exception e) {
            System.out.println("Error de conexión: " + e.getMessage());
            return null;
        }
    }
}