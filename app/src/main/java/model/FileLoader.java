package model;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;


/**
 * This is a class Javadoc comment.
 * File Loader class created.
 */
public class FileLoader {
  private String filePath;

  /**
   * This is file loader.
   *
   * @param filePath as filepath
   */
  public FileLoader(String filePath) {
    this.filePath = filePath;
  }

  /**
   * Data saving to file.
   *
   * @param admin as admin
   */
  public void save(Admin admin) {

    Gson gson = new Gson();
    String adminJson = gson.toJson(admin);
    String membersJson = gson.toJson(admin.getMembers());

    JsonObject jsonObject = new JsonObject();
    jsonObject.add("admin", JsonParser.parseString(adminJson));
    JsonArray membersArray = JsonParser.parseString(membersJson).getAsJsonArray();
    jsonObject.add("members", membersArray);

    try (FileWriter writer = new FileWriter(filePath)) {
      gson.toJson(jsonObject, writer);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  /**
   * Data fetching from file.
   *
   * @return the data
   */
  public Admin fetch() {
    Admin admin = null;
    try (FileReader reader = new FileReader(filePath)) {
      Gson gson = new Gson();
      JsonParser jsonParser = new JsonParser();
      JsonElement parser = jsonParser.parse(reader);
      if (parser.isJsonObject()) {
        JsonObject jsonObject = parser.getAsJsonObject();

        // Deserialize the Person object
        String adminJson = jsonObject.get("admin").toString();
        admin = gson.fromJson(adminJson, Admin.class);

        // Deserialize the list of Product objects
        JsonArray membersArray = jsonObject.get("members").getAsJsonArray();
        for (JsonElement element : membersArray) {
          admin.addMember(gson.fromJson(element, Member.class));
        }
      }
    } catch (IOException e) {
      e.printStackTrace();
    }
    return admin;
  }

}