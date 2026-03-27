import java.util.Scanner;
class Node<T> {
    T data;
    Node<T> next;

    Node(T data) {
        this.data = data;
        this.next = null;
    }
}
class GenericLinkedList<T> {
    private Node<T> head;

    public void insertFirst(T data) {
        Node<T> newNode = new Node<>(data);
        newNode.next = head;
        head = newNode;
    }

    public void insertLast(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node<T> current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    public boolean deleteByValue(T value) {
        if (head == null) {
            System.out.println("Value not found: " + value);
            return false; 
        }

        if (head.data.equals(value ) || head.data==value) {
            head = head.next;
            return true;
        }

        Node<T> current = head;
        while (current.next != null) {
            if (current.next.data.equals(value)|| current.next.data==value) {
                current.next = current.next.next;
                return true; 
            }
            current = current.next;
        }

        System.out.println("Value not found: " + value);
        return false; 
    }



    public void search(T value) {
        Node<T> current = head;
        while (current != null) {
            if (current.data.equals(value) || current.data==value) {
            	 System.out.println("Value found" );
                return;
            }
            current = current.next;
        }
        System.out.println("Value not found" );
    }

    public int count() {
        int count = 0;
        Node<T> current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    public int update(T oldValue, T newValue) {
        Node<T> current = head;
        while (current != null) {
            if (current.data.equals(oldValue) || current.data==oldValue) {
                current.data = newValue;
                return 1;
            }
            current = current.next;
        }
        return -1;
    }

    public void display() {
        Node<T> current = head;
        if (current == null) {
            System.out.println("List is empty.");
            return;
        }
        while (current != null) {
            System.out.print(current.data+" " );
            current = current.next;
        }
        System.out.println("null");
    }
}
public class GenericLinkedListProgram {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GenericLinkedList<Object> list = new GenericLinkedList<>();
        int choice;
        System.out.print("Enter the data type" +"\n"+"1 for Integer"+"\n"+"2 for String"+"\n" +"3 for object ");
        System.out.print("Enter your choice: ");
        int typeChoice1 = scanner.nextInt();

        System.out.println("\nMenu:");
        System.out.println("1. Insert First");
        System.out.println("2. Insert Last");
        System.out.println("3. Delete by Value");
        System.out.println("4. Search");
        System.out.println("5. Count");
        System.out.println("6. Update");
        System.out.println("7. Display");
        System.out.println("8. Exit");

        do {
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter value to insert at the beginning: ");
                    if (typeChoice1 == 1) {
                        int intValue = scanner.nextInt();
                        list.insertFirst(intValue);
                    } 
                    else if (typeChoice1 == 2) {
                        String strValue = scanner.nextLine();
                        list.insertFirst(strValue);
                    }
                    /*else if(typeChoice1 ==3) {
                    	list.insertFirst(obj);
                    }*/
                    else
                    {
                        System.out.println("Invalid type choice!");
                    }
                    break;

                case 2:
                    System.out.print("Enter value to insert at the end: ");
                    if (typeChoice1 == 1) {
                        int intValue = scanner.nextInt();
                        list.insertLast(intValue);
                    } else if (typeChoice1 == 2) {
                        String strValue = scanner.nextLine();
                        list.insertLast(strValue);
                    } 
                   /* else if(typeChoice1 ==3) {
                    	list.insertLast(obj);
                    }*/
                    else {
                        System.out.println("Invalid type choice!");
                    }
                    break;
                    
                case 3:
                    if (typeChoice1 == 1) {
                        System.out.print("Enter value to delete: ");
                        int deleteValue = scanner.nextInt();
                        boolean deleted = list.deleteByValue(deleteValue);
                        if (deleted) {
                            System.out.println("Value deleted: " + deleteValue);
                        }
                        else {
                            System.out.println("Deletion failed");
                        }
                    }
                    /*else if(typeChoice1 ==3) {
                       // boolean deleted = list.deleteByValue(obj);
                       if (deleted) {
                            System.out.println("deleted successfully");
                        }
                        else {
                            System.out.println("Deletion failed");
                        }
                    }*/
                    else {
                        System.out.print("Enter value to delete: ");
                        String deleteValue = scanner.nextLine();
                        boolean deleted = list.deleteByValue(deleteValue);
                        if (deleted) {
                            System.out.println("Value deleted: " + deleteValue);
                        }
                        else {
                            System.out.println("Deletion failed");
                        }
                    }
                    break;

                case 4:
                    if (typeChoice1 == 1) {
                         System.out.print("Enter value to search: ");
                         int searchValue = scanner.nextInt();
                         list.search(searchValue);
                    }
                    /*else if(typeChoice1 ==3) {
                    	list.search(obj);
                    }*/
                    else
                    {
                        System.out.print("Enter value to search: ");
                        String searchValue = scanner.nextLine();
                        list.search(searchValue);
                    }
                    break;

                case 5:
                    System.out.println("Count of nodes: " + list.count());
                    break;

                case 6:
                	if(typeChoice1 == 1) {
                        System.out.print("Enter old value to update: ");
                        int oldValue = scanner.nextInt();
                        System.out.print("Enter new value: ");
                        int newValue = scanner.nextInt();
                        int res=list.update(oldValue, newValue);
                        if(res==1) {
                        	System.out.println("updated successfully");
                        }
                        /*else if(typeChoice1 ==3) {
                        	list.insertFirst(obj);
                        }*/
                        else {
                        	System.out.println("element not found");
                        }
                	}
                	else {
                        System.out.print("Enter old value to update: ");
                        String oldValue = scanner.nextLine();
                        System.out.print("Enter new value: ");
                        String newValue = scanner.nextLine();
                        int res=list.update(oldValue, newValue);
                        if(res==1) {
                        	System.out.println("updated successfully");
                        }
                        else {
                        	System.out.println("element not found");
                        }
                	}
                    break;

                case 7:
                    list.display();
                    break;

                case 8:
                    System.out.println("Exit..");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 8);

        scanner.close();
    }
}