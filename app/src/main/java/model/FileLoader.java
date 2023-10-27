package model;

import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.annotations.Expose;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

/**
 * This is a class Javadoc comment.
 * This is file loading class
 */
public class FileLoader {
  private String filePath;

  public FileLoader(String filePath) {
    this.filePath = filePath;
  }

  /**
   * This is a method Javadoc comment.
   * It saves the admin object to a json file
   *
   * @param admin the admin object
   */
  public void save(Admin admin) {
    Gson gson = new GsonBuilder()
        .setExclusionStrategies(new ExclusionStrategy() {
          @Override
          public boolean shouldSkipField(FieldAttributes f) {
            // Exclude fields with the @Expose annotation
            return f.getAnnotation(Expose.class) != null;
          }

          @Override
          public boolean shouldSkipClass(Class<?> clazz) {
            return false;
          }
        })
        .create();

    List<List<Item>> itemsList = new ArrayList<>();
    List<List<Contract>> contractsList = new ArrayList<>();
    for (Member member : admin.getMembers()) {
      itemsList.add(member.getItems());
      contractsList.add(member.getContracts());
    }

    JsonArray itemsArray = new JsonArray();
    for (List<Item> items : itemsList) {
      JsonArray innerArray = new JsonArray();
      for (Item item : items) {
        String itemJson = gson.toJson(item);
        JsonObject jsonObject = gson.fromJson(itemJson, JsonObject.class);
        innerArray.add(jsonObject);
      }
      itemsArray.add(innerArray);
    }

    JsonArray contractsArray = new JsonArray();
    for (List<Contract> contracts : contractsList) {
      JsonArray innerArray = new JsonArray();
      for (Contract contract : contracts) {
        String contractJson = gson.toJson(contract);
        JsonObject jsonObject = gson.fromJson(contractJson, JsonObject.class);
        innerArray.add(jsonObject);
      }
      contractsArray.add(innerArray);
    }


    JsonObject jsonObject = new JsonObject();
    String adminJson = gson.toJson(admin);
    jsonObject.add("admin", JsonParser.parseString(adminJson));
    String membersJson = gson.toJson(admin.getMembers());
    JsonArray membersArray = JsonParser.parseString(membersJson).getAsJsonArray();
    jsonObject.add("members", membersArray);
    jsonObject.add("items", itemsArray);
    jsonObject.add("contracts", contractsArray);

    try (FileWriter writer = new FileWriter(filePath, Charset.defaultCharset())) {
      gson.toJson(jsonObject, writer);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  /**
   * This class fetches the data.
   *
   * @return the data
   */
  public Admin fetch() {
    Admin admin = null;
    try (FileReader reader = new FileReader(filePath, Charset.defaultCharset())) {
      Gson gson = new Gson();
      JsonParser jsonParser = new JsonParser();
      JsonElement parser = jsonParser.parse(reader);
      if (parser.isJsonObject()) {
        JsonObject jsonObject = parser.getAsJsonObject();

        // Deserialize the Admin object
        JsonObject adminJson = jsonObject.get("admin").getAsJsonObject();
        adminJson.add("members", new JsonArray());
        admin = gson.fromJson(adminJson, Admin.class);

        JsonArray membersArray = jsonObject.get("members").getAsJsonArray();

        JsonArray itemsArray = jsonObject.get("items").getAsJsonArray();
        List<List<Item>> itemsList = new ArrayList<>();
        for (JsonElement element : itemsArray) {
          JsonArray innerArray = element.getAsJsonArray();
          List<Item> items = new ArrayList<>();
          for (JsonElement innerElement : innerArray) {
            JsonObject itemJson = innerElement.getAsJsonObject();
            Item item = gson.fromJson(itemJson, Item.class);
            items.add(item);
          }
          itemsList.add(items);
        }

        JsonArray contractsArray = jsonObject.get("contracts").getAsJsonArray();
        List<List<Contract>> contractsList = new ArrayList<>();
        for (JsonElement element : contractsArray) {
          JsonArray innerArray = element.getAsJsonArray();
          List<Contract> contracts = new ArrayList<>();
          for (JsonElement innerElement : innerArray) {
            JsonObject contractJson = innerElement.getAsJsonObject();
            Contract contract = gson.fromJson(contractJson, Contract.class);
            contracts.add(contract);
          }
          contractsList.add(contracts);
        }

        int index = 0;
        for (JsonElement element : membersArray) {
          JsonObject memberJson = element.getAsJsonObject();
          memberJson.add("items", new JsonArray());
          memberJson.add("contracts", new JsonArray());
          Member member = gson.fromJson(memberJson, Member.class);
          for (Item item : itemsList.get(index)) {
            member.addItem(item);
          }
          for (Contract contract : contractsList.get(index)) {
            member.addContract(contract);
          }
          admin.addMember(member);
          index++;
        }
      }
    } catch (IOException e) {
      e.printStackTrace();
    }
    return admin;
  }


}
