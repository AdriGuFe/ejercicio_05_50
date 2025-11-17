public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("Introduzca la altura (5 como mínimo): ");
        int altura = Integer.parseInt(System.console().readLine());
        System.out.print("Introduzca el número de espacios entre los números (1 como mínimo): ");
        int espacios = Integer.parseInt(System.console().readLine());
        for (int i = 0; i < altura; i++) {
            System.out.print("*");
            for (int j = 0; j < espacios; j++) {
                System.out.print("o");
            }
            if (i == 0 || i == altura / 2 || i == altura - 1)
                for (int j = 0; j < 4; j++) {
                    System.out.print("*");
                }
            else if (i == 1) {
                System.out.print("*");
                for (int j = 0; j < 3 + espacios; j++) {
                    System.out.print("o");
                }
            } else
                for (int j = 0; j < 3 + espacios; j++) {
                    if (j == 3)
                        System.out.print("*");
                    else
                        System.out.print("o");
                }
            
            
            if(i == 0 || i == altura / 2 || i == altura - 1)
            for (int j = 0; j < espacios; j++) {
                System.out.print(" ");
            }
            if (i == 0 || i == altura / 2 || i == altura - 1)
                for (int j = 0; j < 4; j++) {
                    System.out.print("*");
                }
            else if(i==1)
                System.out.print("*");
            else if(i>2){
                for(int j=0;j<4;j++){
                    System.out.print("o");
                }
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
