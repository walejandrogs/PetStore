package io.petstore.swagger.utils;
import io.petstore.swagger.models.user.UserModel;
import static io.petstore.swagger.utils.Excel.readByHeader;

public class UserProvider {

    private static final String FILE_PATH = "C:\\Servicios\\src\\test\\sources\\Data\\Data.xlsx";

    public static final String SHEET_POST = "postUser";
    public static final String SHEET_PUT = "putUser";
    public static final String SHEET_GET = "getUser";

    public static UserModel fromExcel(String sheetName) {

        return UserModel.builder()
                .id(Long.parseLong(readByHeader(FILE_PATH, sheetName, 1, "ID")))
                .userName(readByHeader(FILE_PATH, sheetName, 1, "userName"))
                .firstName(readByHeader(FILE_PATH, sheetName, 1, "firstName"))
                .lastName(readByHeader(FILE_PATH, sheetName, 1, "lastName"))
                .email(readByHeader(FILE_PATH, sheetName, 1, "email"))
                .password(readByHeader(FILE_PATH, sheetName, 1, "password"))
                .phone(readByHeader(FILE_PATH, sheetName, 1, "phone"))
                .userStatus(0)
                .build();

    }

    public static String getUserNameFromExcel(String sheet) {
        return Excel.readByHeader(FILE_PATH, sheet, 1, "userName");
    }

    public static String getEndpoint(String sheet) {
        return Excel.readByHeader(FILE_PATH, sheet, 1, "endpoint");
    }

    public static int getExpectedStatus(String sheet) {
        String status = Excel.readByHeader(FILE_PATH, sheet, 1, "code");
        return (status.isEmpty()) ? 200 : Integer.parseInt(status.split("\\.")[0]);
    }
}
