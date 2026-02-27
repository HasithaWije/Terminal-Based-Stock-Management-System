import java.util.Arrays;
import java.util.Scanner;

public class Main {
    private static final Scanner input = new Scanner(System.in);

    // Stored username and password.
    static String userName = "Hasitha";
    static String password = "1234";

    // store suppliers
    static String[][] supplier = new String[0][2];
    // store item category
    static String[] itemCategory = new String[0];
    // store item details
    static String[][] itemDetails = new String[0][6];

    private final static void clearConsole() {
        // Retrieves the operating system name in two forms: original and lowercase.
        final String os = System.getProperty("os.name");
        final String os2 = System.getProperty("os.name").toLowerCase();
        try {
            if (os.equals("Linux")) {
                System.out.print("\033\143");

                // check window name for both format : original and lowercase.
            } else if (os.equals("Windows") || os2.contains("win")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();

            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (final Exception e) {
            // handle the exception
            System.err.println(e.getMessage());
        }
    }

    public static void login() {
        clearConsole();
        printPageTitle("LOGIN PAGE");
        // if user name correct exit the loop otherwise repeat until username is
        // correct.
        do {
            System.out.print("\nUser name : ");
            String uName = input.nextLine();
            if (uName.equals(userName)) {
                break;
            } else {
                System.out.println("user name is invalid. please try again!");
            }
        } while (true);
        // if password correct exit the loop otherwise repeat until password is correct.
        do {
            System.out.print("\nPassword : ");
            String pass = input.nextLine();
            if (pass.equals(password)) {
                break;
            } else {
                System.out.println("password is incorrect. please try again!");
            }
        } while (true);
        return;
    }

    public static void goToHomePage() {
        do {
            clearConsole();
            printPageTitle("WELCOME TO PIGEON SERVICE STOCK MANAGEMENT SYSTEM");

            System.out.print("\n\n");
            System.out.printf("%-60s", "[1] Change the Credentials");
            System.out.println("[2] Supplier Manage");
            System.out.printf("%-60s", "[3] Stock Manage");
            System.out.println("[4] Log Out");
            System.out.printf("%-60s", "[5] Exit the system");
            System.out.print("\n\n");

            System.out.print("Enter option to continue > ");
            char option = input.next().charAt(0);
            input.nextLine();

            boolean isInvalid = false;
            switch (option) {
                case '1' -> changeCredential();
                case '2' -> manageSupplier();
                case '3' -> manageStock();
                case '4' -> login();
                case '5' -> exitSystem();
                default -> isInvalid = true;
            }
            if (isInvalid) {
                System.out.println("Invalid option. Please try again.");
                System.out.println("press enter to continue...");
                input.nextLine();
            }
        } while (true);
    }

    // Change the Credentials
    public static void changeCredential() {
        clearConsole();
        printPageTitle("CREDENTIAL MANAGE");

        boolean yes;
        // verify user name
        do {
            System.out.print("\n\nPlease enter the user name to verify it's you : ");
            String userN = input.nextLine();
            if (userN.equals(userName)) {
                break;
            } else {
                System.out.println("Invalid user name. Try again!\n");
            }
        } while (true);

        System.out.println("\nHey " + userName + "!");
        // verify password
        do {
            System.out.print("\nEnter your current password : ");
            String passW = input.nextLine();
            if (passW.equals(password)) {
                break;
            } else {
                System.out.println("Incorrect password. Try again!");
            }
        } while (true);

        System.out.print("Enter new password : ");
        String newPassword = input.nextLine();
        password = newPassword;

        System.out.print("\nPassword change successfully! Do you want to go home page (Y/N) ");
        yes = getYesOrNo("Do you want to go home page?");
        if (!yes) {
            login();
            return;
        }
        return;
    }

    // Manage supplier page.
    public static void manageSupplier() {
        do {
            clearConsole();
            printPageTitle("SUPPLIER MANAGE");

            System.out.print("\n\n");
            System.out.printf("%-60s", "[1] Add Supplier");
            System.out.println("[2] Update Supplier");
            System.out.printf("%-60s", "[3] Delete Supplier");
            System.out.println("[4] View Supplier");
            System.out.printf("%-60s", "[5] Search Supplier");
            System.out.println("[6] Home Page");
            System.out.print("\n");

            System.out.print("Enter option to continue > ");
            char option = input.next().charAt(0);
            input.nextLine();

            boolean isInvalid = false;
            switch (option) {
                case '1' -> addSupplier();
                case '2' -> updateSupplier();
                case '3' -> deleteSupplier();
                case '4' -> viewSupplier();
                case '5' -> searchSupplier();
                case '6' -> {
                    return;
                }
                default -> isInvalid = true;
            }
            if (isInvalid) {
                System.out.println("Invalid option. Please try again.");
                System.out.println("press enter to continue...");
                input.nextLine();
            }
        } while (true);
    }

    // Add supllier page.
    public static void addSupplier() {
        do {
            clearConsole();
            printPageTitle("ADD SUPPLIER");
            System.out.print("\n\n");

            int row = supplier.length + 1;
            int column = 2;
            String[][] tempSupplier = new String[row][column];
            for (int i = 0; i < supplier.length; i++) {
                for (int j = 0; j < column; j++) {
                    tempSupplier[i][j] = supplier[i][j];
                }
            }
            String newSupplierID;
            boolean isExit;
            do {
                isExit = true;
                System.out.print("Supplier ID : ");
                newSupplierID = input.nextLine();

                if (newSupplierID.length() == 0 || newSupplierID.charAt(0) != 'S') {
                    System.out.println("Supplier ID must start with 'S' \n");
                    isExit = false;
                    continue;
                }
                for (int i = 0, columnNo = 0; i < row - 1; i++) {
                    if (tempSupplier[i][columnNo].equals(newSupplierID)) {
                        System.out.println("Already exists. Try another supplier ID!\n");
                        isExit = false;
                        break;
                    }
                }
            } while (!isExit);

            tempSupplier[row - 1][0] = newSupplierID;
            System.out.print("Supplier Name : ");
            tempSupplier[row - 1][1] = input.nextLine();

            supplier = tempSupplier;

            System.out.print("\nAdded successfully! Do you want to add another supplier (Y/N)? ");
            boolean yes = getYesOrNo("Do you want to add another supplier ");
            if (!yes) {
                return;
            }
        } while (true);
    }

    // Update supplier page.
    public static void updateSupplier() {
        do {
            clearConsole();
            printPageTitle("UPDATE SUPPLIER");
            boolean updateAnother = updateOrDeleteOrSearch("update");
            if (!updateAnother) {
                return;
            }
        } while (true);
    }

    // Delete supplier page.
    public static void deleteSupplier() {
        do {
            clearConsole();
            printPageTitle("DELETE SUPPLIER");
            boolean deleteAnother = updateOrDeleteOrSearch("delete");
            if (!deleteAnother) {
                return;
            }
        } while (true);
    }

    // View supplier page.
    public static void viewSupplier() {
        clearConsole();
        printPageTitle("VIEW SUPPLIER");
        System.out.print("\n\n");
        boolean yes;

        String[][] columnTitle = { { "SUPPLIER ID", "SUPPLIER NAME" } };
        int[] columnLengths = { 20, 30 }; // table each column length.
        final int column = 2;

        printTableLine(columnLengths, column);
        createTable(columnTitle, columnLengths, column);
        createTable(supplier, columnLengths, column);

        System.out.print("Do you want to go supplier manage page? (Y/N) : ");
        yes = getYesOrNo("Do you want to go supplier manage page?");
        if (yes) {
            return;
        } else {
            exitSystem();
        }
    }

    // Search supplier page.
    public static void searchSupplier() {
        do {
            clearConsole();
            printPageTitle("SEARCH SUPPLIER");

            boolean searchAnother = updateOrDeleteOrSearch("search");
            if (!searchAnother) {
                return;
            }
        } while (true);
    }

    // Update, delete or search supplier records!
    public static boolean updateOrDeleteOrSearch(String task) {
        System.out.print("\n\n");
        boolean yes;

        // Check if supplier record is empty.
        if (supplier.length == 0) {

            System.out.println("No supplier records exist!");
            System.out.println("press enter to continue...");
            input.nextLine();
            return false;
        }
        do {
            System.out.print("Supplier ID   : ");
            String supplierID = input.nextLine();

            for (int i = 0; i < supplier.length; i++) {
                if (supplier[i][0].equals(supplierID)) {
                    switch (task) {
                        case "update":
                            System.out.println("Supplier Name : " + supplier[i][1]);
                            System.out.print("\nEnter the new Supplier Name : ");
                            supplier[i][1] = input.nextLine();
                            break;
                        case "delete":
                            String[][] array = removeRow(supplier, i);
                            supplier = array;
                            break;
                        case "search":
                            System.out.println("Supplier Name : " + supplier[i][1]);
                            System.out.println();
                            break;
                        default:
                            break;
                    }
                    System.out.print(task + " successfully! Do you want to " + task + " another supplier? (Y/N) :");
                    yes = getYesOrNo("Do you want to " + task + " another supplier?");
                    return yes;
                }
            }
            System.out.println("Can't find supplier ID. Try again!\n");
        } while (true);
    }

    // remove one row from supplier.
    public static String[][] removeRow(String[][] array, int removedRow) {
        int row = array.length;
        int column = 2;
        String[][] tempArray = new String[row - 1][column];

        for (int i = 0, k = 0; i < row; i++) {
            if (i == removedRow) {
                continue;
            }
            for (int j = 0; j < column; j++) {
                tempArray[k][j] = array[i][j];
            }
            k++;
        }
        return tempArray;
    }

    public static boolean manageStock() {
        do {
            clearConsole();
            printPageTitle("STOCK MANAGEMENT");
            System.out.print("\n\n");

            System.out.printf("%-60s", "[1] Manage Item Categories");
            System.out.println("[2] Add Item");
            System.out.printf("%-60s", "[3] Get Items Supplier Wise");
            System.out.println("[4] View Items");
            System.out.printf("%-60s", "[5] Rank Items per Unit Price");
            System.out.println("[6] Home Page");
            System.out.print("\n");

            boolean isInvalid = false;

            System.out.print("\nEnter option to continue > ");
            char option = input.next().charAt(0);
            input.nextLine();

            switch (option) {
                case '1' -> manageItemCategories();
                case '2' -> addItem();
                case '3' -> searchItemSupplierWise();
                case '4' -> viewItem();
                case '5' -> rankUnitPrice();
                case '6' -> {
                    // Home Page
                    return false;
                }
                default -> isInvalid = true;
            }
            if (isInvalid) {
                System.out.println("Invalid option. Please try again.");
                System.out.println("press enter to continue...");
                input.nextLine();
            }
        } while (true);
    }

    public static void manageItemCategories() {
        do {
            clearConsole();
            printPageTitle("MANAGE ITEM CATEGORY");
            System.out.print("\n\n");

            System.out.printf("%-60s", "[1] Add New Item Category");
            System.out.println("[2] Delete Item Category");
            System.out.printf("%-60s", "[3] Update Item Category");
            System.out.println("[4] Stock Management");
            System.out.print("\n");

            boolean isInvalid = false;

            System.out.print("Enter option to continue > ");
            char option = input.next().charAt(0);
            input.nextLine();

            switch (option) {
                case '1' -> addItemCategory();
                case '2' -> deleteItemCategory();
                case '3' -> updateItemCategory();
                case '4' -> {
                    // Go back to Stock Management
                    return;
                }
                default -> isInvalid = true;
            }
            if (isInvalid) {
                System.out.println("Invalid option. Please try again.");
                System.out.println("press enter to continue...");
                input.nextLine();
            }
        } while (true);
    }

    public static void addItemCategory() {
        do {
            clearConsole();
            printPageTitle("ADD ITEM CATEGORY");
            System.out.print("\n\n");

            String[] temp = new String[itemCategory.length + 1];
            boolean yes;

            if (itemCategory.length != 0) {
                for (int i = 0; i < itemCategory.length; i++) {
                    temp[i] = itemCategory[i];
                }
            }
            String category;
            do {
                System.out.print("Enter the new item category: ");
                category = input.nextLine();
                boolean exists = false;

                for (int i = 0; i < itemCategory.length; i++) {
                    if (itemCategory[i].equalsIgnoreCase(category)) {
                        System.out.println("Item category already exists. Try another!\n");
                        exists = true;
                        break;
                    }
                }
                if (!exists) {
                    break;
                }
            } while (true);

            temp[temp.length - 1] = category;
            itemCategory = temp;

            System.out.print("\nAdded successfully! Do you want to add another category? (Y/N) : ");
            yes = getYesOrNo("Do you want to add another category?");
            if (!yes) {
                return;
            }
        } while (true);
    }

    public static void deleteItemCategory() {
        do {
            clearConsole();
            printPageTitle("DELETE ITEM CATEGORY");
            System.out.print("\n\n");

            boolean deleteAnother = deleteOrUpdateItemCategory("delete");
            if (!deleteAnother) {
                return;
            }
        } while (true);
    }

    public static void updateItemCategory() {
        do {
            clearConsole();
            printPageTitle("UPDATE ITEM CATEGORY");
            System.out.print("\n\n");

            boolean deleteAnother = deleteOrUpdateItemCategory("update");
            if (!deleteAnother) {
                return;
            }
        } while (true);
    }

    public static boolean deleteOrUpdateItemCategory(String task) {
        if (itemCategory.length == 0) {
            System.out.println("No item category records exist!");
            System.out.println("press enter to continue...");
            input.nextLine();
            return false;
        }
        boolean yes = false;
        do {
            System.out.print("Enter item category : ");
            String category = input.nextLine();

            boolean isExists = false;
            for (int i = 0; i < itemCategory.length; i++) {
                if (itemCategory[i].equalsIgnoreCase(category)) {
                    isExists = true;

                    switch (task) {
                        case "delete":
                            String[] temp = new String[itemCategory.length - 1];
                            for (int j = 0, k = 0; j < itemCategory.length; j++) {
                                if (i == j) {
                                    continue;
                                }
                                temp[k++] = itemCategory[j];
                            }
                            itemCategory = temp;
                            System.out.print("\n\nDelete successfully! Do you want to delete another? (Y/N) : ");
                            yes = getYesOrNo("Do you want to delete another?");
                            return yes;

                        case "update":
                            System.out.print("Enter the new item category name : ");
                            itemCategory[i] = input.nextLine();
                            System.out.print("\n\nUpdate successfully! Do you want to update another? (Y/N) : ");
                            yes = getYesOrNo("Do you want to update another?");
                            return yes;

                        default:
                            break;
                    }
                }
            }
            if (!isExists) {
                System.out.println("Can't find item category. Try again!\n");
            }
        } while (true);
    }

    public static void addItem() {
        do {
            clearConsole();
            printPageTitle("ADD ITEM");
            System.out.print("\n\n");
            boolean yes;
            if (itemCategory.length == 0) {
                System.out.println("OOPS! It seems that you don't have any item categories in the system.");
                System.out.print("Do you want to add new item category? (Y/N) : ");
                boolean addCategory = getYesOrNo("Do you want to add new item category?");
                if (addCategory) {
                    addItemCategory();
                }
                return;
            }
            if (supplier.length == 0) {
                System.out.println("OOPS! It seems that you don't have any suppliers in the system.");
                System.out.print("Do you want to add new supplier? (Y/N) : ");
                boolean addSupplier = getYesOrNo("Do you want to add new supplier?");
                if (addSupplier) {
                    addSupplier();
                }
                return;
            }
            // add new item code.
            addItemCode();
            getSupplierNumber();
            getCategoryNumber();
            System.out.println();

            String description;
            do {
                System.out.print("Description  : ");
                description = input.nextLine();
                if (description == null || description.isEmpty()) {
                    System.out.println("Empty input");
                    continue;
                }
                break;
            } while (true);
            itemDetails[itemDetails.length - 1][2] = description;

            String unitPrice3;
            do {
                System.out.print("Unit price   : ");
                String unitPrice = input.nextLine();
                boolean valid = checkIsNumeric(unitPrice);
                if (!valid) {
                    continue;
                }
                unitPrice = "0" + unitPrice;
                double unitPrice2 = Double.parseDouble(unitPrice);
                unitPrice3 = String.format("%.2f", unitPrice2);
                if (unitPrice2 == Math.abs(Double.parseDouble(unitPrice3))) {
                    break;
                }
                System.out.println("Invalid Price. Re-Enter Valid Price.");
            } while (true);

            String finalUnitPrice = String.format("%20s", unitPrice3);
            itemDetails[itemDetails.length - 1][3] = finalUnitPrice;

            int qtyOnHand2;
            do {
                System.out.print("Qty  on hand : ");
                String startQTYHand = input.nextLine();
                boolean valid = checkIsNumeric(startQTYHand);
                if (!valid) {
                    continue;
                }
                startQTYHand = "0" + startQTYHand;
                double qtyOnHand = Double.parseDouble(startQTYHand);
                qtyOnHand2 = (int) qtyOnHand;
                if (qtyOnHand == Math.abs(qtyOnHand2)) {
                    break;
                }
                System.out.println("Invalid QTY. Re-Enter Valid QTY.");
            } while (true);

            String finalQty = String.format("%15s", String.valueOf(qtyOnHand2));
            itemDetails[itemDetails.length - 1][4] = finalQty;

            System.out.print("\nAdded successfully! Do you want to add another item? (Y/N) ");
            yes = getYesOrNo("Do you want to add another item?");
            if (!yes) {
                return;
            }
        } while (true);
    }

    public static boolean checkIsNumeric(String value) {
        if (value == null || value.isEmpty()) {
            System.out.println("Empty input");
            return false;
        }
        for (int i = 0, k = 0; i < value.length(); i++) {
            int ascii = (int) value.charAt(i);
            // System.out.println(ascii);
            if ((ascii == 46 && k++ == 0) || (ascii >= 48 && ascii <= 57)) {
                continue;
            }
            System.out.println("invalid input");
            return false;
        }
        return true;
    }

    public static void getCategoryNumber() {
        String[][] tempCategory = new String[itemCategory.length][2];
        for (int i = 0; i < tempCategory.length; i++) {
            for (int j = 0; j < 2; j++) {
                if (j == 0) {
                    tempCategory[i][j] = String.valueOf(i + 1);
                } else {
                    tempCategory[i][j] = itemCategory[i];
                }
            }
        }
        System.out.println("\nItem Categories : ");
        String[][] columnTitles = { { "#", "CATEGORY NAME" } };
        int[] columnLength = { 10, 30 };

        printTableLine(columnLength, 2);
        createTable(columnTitles, columnLength, 2);
        createTable(tempCategory, columnLength, 2);

        do {
            System.out.print("\nEnter the category number > ");
            String cNum = input.nextLine();

            for (int i = 0; i < tempCategory.length; i++) {
                if (tempCategory[i][0].equals(cNum)) {
                    itemDetails[itemDetails.length - 1][5] = tempCategory[i][1];
                    return;
                }
            }
            System.out.println("Invalid category number. Try again!");
        } while (true);
    }

    public static void getSupplierNumber() {
        String[][] tempSupplier = new String[supplier.length][3];
        for (int i = 0; i < tempSupplier.length; i++) {
            for (int j = 0, k = 0; j < 3; j++) {
                if (j == 0) {
                    tempSupplier[i][j] = String.valueOf(i + 1);
                } else {
                    tempSupplier[i][j] = supplier[i][k++];
                }
            }
        }
        System.out.println("\nSuppliers list : ");
        String[][] columnTitles = { { "#", "SUPPLIER ID", "SUPPLIER NAME" } };
        int[] columnLength = { 10, 20, 30 };

        printTableLine(columnLength, 3);
        createTable(columnTitles, columnLength, 3);
        createTable(tempSupplier, columnLength, 3);

        do {
            System.out.print("\nEnter the supplier number > ");
            String sNum = input.nextLine();

            for (int i = 0; i < tempSupplier.length; i++) {
                if (tempSupplier[i][0].equals(sNum)) {
                    itemDetails[itemDetails.length - 1][0] = tempSupplier[i][1];
                    return;
                }
            }
            System.out.println("Invalid supplier number. Try again!");
        } while (true);
    }

    public static void addItemCode() {
        int row = itemDetails.length + 1;
        int column = 6;
        int columnIndex = 1;
        String[][] tempItemDetails = new String[row][column];
        for (int i = 0; i < itemDetails.length; i++) {
            for (int j = 0; j < column; j++) {
                tempItemDetails[i][j] = itemDetails[i][j];
            }
        }
        String newItemCode;
        boolean isExit;
        do {
            isExit = true;
            System.out.print("Item Code : ");
            newItemCode = input.nextLine();
            if (newItemCode.length() == 0 || newItemCode.charAt(0) != 'I') {
                System.out.println("Item Code must start with 'I' \n");
                isExit = false;
                continue;
            }
            for (int i = 0; i < itemDetails.length; i++) {
                if (tempItemDetails[i][columnIndex].equals(newItemCode)) {
                    System.out.println("Already exists. Try another Item Code!\n");
                    isExit = false;
                    break;
                }
            }
        } while (!isExit);
        tempItemDetails[tempItemDetails.length - 1][columnIndex] = newItemCode;
        itemDetails = tempItemDetails;
    }

    public static void searchItemSupplierWise() {
        do {
            clearConsole();
            printPageTitle("SEARCH ITEM SUPPLIER WISE");
            System.out.print("\n\n");

            String supplierID;
            boolean yes;

            if (supplier.length == 0) {
                System.out.println("No supplier records exist!");
                System.out.println("press enter to continue...");
                input.nextLine();
                return;
            }
            do {
                System.out.print("Supplier ID : ");
                supplierID = input.nextLine();
                boolean isExists = false;

                for (int i = 0; i < supplier.length; i++) {
                    if (supplier[i][0].equals(supplierID)) {
                        System.out.println("Supplier Name : " + supplier[i][1]);
                        System.out.println();
                        isExists = true;
                        break;
                    }
                }
                if (isExists) {
                    break;
                }
                System.out.println("Can't find supplier id. Try again!\n");
            } while (true);
            String[][] itemSupWise = new String[0][5];

            if (itemDetails.length != 0) {

                for (int i = 0; i < itemDetails.length; i++) {
                    if (supplierID.equals(itemDetails[i][0])) {
                        String[][] temp = new String[itemSupWise.length + 1][5];
                        for (int j = 0; j < itemSupWise.length; j++) {
                            temp[j] = Arrays.copyOf(itemSupWise[j], itemSupWise[j].length);
                        }
                        for (int a = 0; a < 5; a++) {
                            temp[temp.length - 1][a] = itemDetails[i][a + 1];
                        }
                        itemSupWise = temp;
                    }
                }
            }
            if (itemSupWise.length == 0) {
                System.out.print("No item record for this supplier! Do you want to search another supplier? (Y/N) ");
            } else {

                String[][] columnTitle = { { "ITEM CODE", "DESCRIPTION", "UNIT PRICE", "QTY ON HAND", "CATEGORY" } };
                int[] columnLengths = { 15, 30, 25, 25, 20 };
                printTableLine(columnLengths, 5);
                createTable(columnTitle, columnLengths, 5);
                createTable(itemSupWise, columnLengths, 5);

                System.out.print("\nSearch successfully! Do you want to search another supplier? (Y/N) ");
            }
            yes = getYesOrNo("Do you want to search another supplier?");
            if (!yes) {
                return;
            }
        } while (true);
    }

    public static void viewItem() {
        clearConsole();
        printPageTitle("VIEW ITEM");
        System.out.print("\n\n");

        boolean yes;
        if (itemCategory.length == 0) {
            System.out.println("No Records!");
        } else {
            for (int i = 0; i < itemCategory.length; i++) {
                String[][] categoryWise = new String[0][5];

                for (int j = 0; j < itemDetails.length; j++) {
                    if (itemDetails[j][5].toLowerCase().equals(itemCategory[i].toLowerCase())) {
                        categoryWise = addRow(categoryWise, itemDetails[j]);
                    }
                }
                System.out.println(itemCategory[i] + " : ");
                String[][] columnTitle = { { "SID", "CODE", "DESC", "PRICE", "QTY" } };
                int[] columnLengths = { 15, 15, 20, 25, 20 };

                printTableLine(columnLengths, 5);
                createTable(columnTitle, columnLengths, 5);
                createTable(categoryWise, columnLengths, 5);
                System.out.println();
            }
        }
        System.out.print("Do you want to go stock manage page? (Y/N) ");
        yes = getYesOrNo("Do you want to go stock manage page?");
        if (yes) {
            return;
        } else {
            exitSystem();
        }
    }

    public static String[][] addRow(String[][] array, String[] elements) {
        String[][] tempArray = new String[array.length + 1][5];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < 5; j++) {
                tempArray[i][j] = array[i][j];
            }
        }
        for (int i = 0; i < 5; i++) {
            tempArray[tempArray.length - 1][i] = elements[i];
        }
        return tempArray;
    }

    public static void rankUnitPrice() {
        clearConsole();
        printPageTitle("RANKED UNIT PRICE");
        System.out.print("\n\n");

        boolean yes;
        String[][] tempItemDe = new String[itemDetails.length][];
        for (int i = 0; i < itemDetails.length; i++) {
            tempItemDe[i] = Arrays.copyOf(itemDetails[i], itemDetails[i].length);
        }

        for (int i = 0; i < tempItemDe.length - 1; i++) {
            for (int j = 0; j < tempItemDe.length -i -1; j++) {
                Double unitPriceOne = Double.parseDouble(tempItemDe[j][3]);
                Double unitPriceTwo = Double.parseDouble(tempItemDe[j+1][3]);
                if (unitPriceOne > unitPriceTwo) {

                    String[] temp = tempItemDe[j];
                    tempItemDe[j] = tempItemDe[j+1];
                    tempItemDe[j+1] = temp;
                }
            }
        }
        String[][] columnTitle = { { "SID", "CODE", "DESC", "PRICE", "QTY", "CATEGORY" } };
        int[] columnLengths = { 15, 15, 20, 25, 20, 20 };

        printTableLine(columnLengths, 6);
        createTable(columnTitle, columnLengths, 6);
        createTable(tempItemDe, columnLengths, 6);

        System.out.print("Do you want go stock manage page? (Y/N) ");
        yes = getYesOrNo("Do you want go stock manage page?");
        if (yes) {
            return;
        } else {
            exitSystem();
        }
    }

    // Get Yes or No from user.
    public static boolean getYesOrNo(String message) {
        do {
            String yesOrNo = input.nextLine();
            if (yesOrNo.equalsIgnoreCase("y")) {
                return true;
            } else if (yesOrNo.equalsIgnoreCase("n")) {
                return false;
            } else {
                System.out.println("\nPlease enter only Y (- for Yes) or N (- for No) ");
                System.out.print(message + " (Y/N) : ");
            }
        } while (true);
    }

    // Exit the program.
    public static void exitSystem() {
        clearConsole();
        System.out.println(".........................");
        System.out.println("Program exited with code : 0");
        System.out.println("Press return to continue...");
        input.nextLine();

        System.out.println("Program End!");

        System.exit(0);
    }

    // Print title of pages.
    public static void printPageTitle(String title) {
        String line = "--------------------------------------------------------------------------------------------------";
        int beSpaces = (line.length() - title.length()) / 2;
        int afSpaces = (line.length() - beSpaces) - title.length();

        System.out.println("+" + line + "+");
        System.out.printf("|%" + beSpaces + "s", "");
        System.out.print(title);
        System.out.printf("%" + (afSpaces + 1) + "s", "|");
        System.out.println();
        System.out.println("+" + line + "+");
    }

    // print table line only.
    public static void printTableLine(int[] columnLength, int column) {
        System.out.print("+");
        for (int i = 0; i < column; i++) {
            for (int j = 0; j < columnLength[i]; j++) {
                System.out.print("-");
            }
            System.out.print("+");
        }
        System.out.println();
    }

    // Create tables.
    public static void createTable(String[][] array, int[] coLength, int column) {
        for (int i = 0; i < array.length; i++) {
            System.out.print("|");
            for (int j = 0; j < column; j++) {
                String item;
                if (j > array[i].length - 1) {
                    item = "null";
                } else {
                    item = array[i][j];
                    // Add 4 spaces at the end to avoid errors
                    int ln = item.length();
                    if (ln > coLength[j] - 2 && (ln < coLength[j] + 3)) {
                        item = item + "    ";
                    }
                }
                // spaces before the String.
                int beSpaces = (coLength[j] - item.length()) / 2;
                System.out.printf("%" + beSpaces + "s", "");
                System.out.print(item);
                // spaces after the string.
                int afSpaces = (coLength[j] - beSpaces) - item.length();
                System.out.printf("%" + (afSpaces + 1) + "s", "|");
            }
            System.out.println();
        }
        printTableLine(coLength, column);
    }

    public static void main(String[] args) {
        login();
        goToHomePage();
    }
}