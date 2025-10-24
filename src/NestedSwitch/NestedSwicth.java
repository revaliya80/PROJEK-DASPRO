package NestedSwitch;

public class NestedSwicth {
    public String getSelection(int category, int choice) {
        String result = "";

        switch (category) {
            case 1: // Category 1 = Drink
                switch (choice) {
                    case 1:
                        result = "1, You selected: Tea";
                        break;
                    case 2:
                        result = "1, You selected: Coffee";
                        break;
                    default:
                        result = "1, Invalid drink choice";
                        break;
                }
                break;

            case 2: // Category 2 = Food
                switch (choice) {
                    case 1:
                        result = "2, You selected: Pizza";
                        break;
                    case 2:
                        result = "2, You selected: Burger";
                        break;
                    default:
                        result = "2, Invalid food choice";
                        break;
                }
                break;

            default:
                result = category + ", Invalid category";
                break;
        }

        return result;
    }
}