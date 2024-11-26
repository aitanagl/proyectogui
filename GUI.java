import java.awt.*; 
import java.awt.event.*; 
import javax.swing.*;
import javax.swing.border.EmptyBorder; 

public class GUI extends JFrame {

    //paneles
    private JLayeredPane layeredPane; //Panel que permite superponer componentes (para el fondo)
    private JPanel panelImagenFondo; //Panel con la imagen de fondo del avion
    private JPanel panelFondo; //Panel donde van a estar todos los componentes (JButton, JTextField, etc)
    private JPanel panelIzquierdo; //Panel con información de reservas
    private JPanel panelDerecho; //Panel con grilla de asientos
    private JPanel panelButacas; //Panel de asientos
    private JPanel datosPanel; //Panel con información de reservas
    private JPanel topPanelSup; //Panel con dniInput 
    private JPanel topPanelInf; //Panel con botones Consultar y Reservar
    private JPanel topPanel; //Panel contenedor de topPanelSup y topPanelInf

    //botones
    private JButton [][] botones; //Botones para asientos
    private MiBoton botonConsultar,botonReservar;
    private MiBoton botonEliminarReserva, botonAceptar, botonAceptarReserva, botonCancelar;

    //textFields
    private JTextField InputDni;//Campo para que el usuario ingrese dni

    //labels y textField
    private JLabel etiquetaDni;
    private JLabel etiquetaNombre;
    private JLabel etiquetaApellido;
    private JLabel etiquetaCodTicket;
    private JLabel etiquetaUbicacion;

    private JTextField labelDni;
    private JTextField labelNombre;
    private JTextField labelApellido;
    private JTextField labelCodTicket;
    private JTextField labelUbicacion;

    //lógica
    private Logica logica;
    private int prevI = -1; // Índice de fila del botón previamente seleccionado
    private int prevJ = -1; // Índice de columna del botón previamente seleccionado

    //constructor
    public GUI(){         
        super("AereoLineas UNS");
        logica = new Logica();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(new Dimension(600, 700));
        inicializarGUI();
        setVisible(true);
    }

    //metodo privado para inicializar las componentes     
    private void inicializarGUI() {

        // Creo el panel que permite superponer componentes (para el fondo)
        layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(new Dimension(600, 700));
        
        // Escalar la imagen al tamaño del panel
        ImageIcon imgPanel = new ImageIcon(getClass().getResource("avion_fondo.jpg"));
        Image imagen = imgPanel.getImage(); // Obtener la imagen del ImageIcon
        Image imagenEscalada = imagen.getScaledInstance(600, 700, Image.SCALE_SMOOTH); // Escalar la imagen
        ImageIcon imgEscalada = new ImageIcon(imagenEscalada); // Crear un nuevo ImageIcon con la imagen escalada

        // Crear el panel de fondo con la imagen
        panelImagenFondo = new JPanel();
        panelImagenFondo.setBounds(0, 0, 600, 700); // Ajustar tamaño y posición en el JLayeredPane
        JLabel lpImage = new JLabel(imgEscalada); // Asignar la imagen escalada al JLabel
        panelImagenFondo.add(lpImage);

        // Crear el panel de fondo, el cual va a tener los datos de las reservas y los asientos.
        panelFondo = new JPanel(new GridLayout(1, 2));
        panelFondo.setBounds(0, 0, 600, 700); // Mismo tamaño y posición que el fondo
        panelFondo.setOpaque(false); // Hacer transparente para ver el fondo
        
        //Panel con información de las reservas
        panelIzquierdo = new JPanel(new GridLayout(3,1));
        panelIzquierdo.setOpaque(false);
        panelIzquierdo.setBorder(new EmptyBorder(0, 50, 0, 0));

        // Crear el panelDerecho con los asientos
        panelDerecho = new JPanel(new BorderLayout());
        panelDerecho.setOpaque(false);

        //Panel con dni y botones de consultar y reservar
        topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        
        // Crear el JTextField para el DNI
        InputDni = new JTextField(8);
        OyenteTextField OyenteTextField = new OyenteTextField();
        InputDni.addActionListener(OyenteTextField);
        
        //Parte superior del panel topPanel (inputDni)
        topPanelSup = new JPanel();
        topPanelSup.setOpaque(false);

        //Parte inferior del panel topPanel (botones Consultar y Reservar)
        topPanelInf = new JPanel();
        topPanelInf.setOpaque(false);

        
        //TODO_Declarar y crear el OyenteBotonConsultar
        botonConsultar = new MiBoton("Consultar");
        botonConsultar.addActionListener(new OyenteBotonConsultar());

        //TODO_Registrar el oyente al botón
        botonConsultar.setEnabled(false); //inicialmente se encuentra deshabiliado

        //TODO_Declarar y crear el OyenteBotonReserva
        botonReservar = new MiBoton("Reservar");
        botonReservar.addActionListener(new OyenteBotonReserva());

        //TODO_Registrar el oyente al botón
        botonReservar.setEnabled(false); //inicialmente se encuentra deshabiliado

        //Boton para eliminar la reserva consultada
        //TODO_Declarar y crear el OyenteBotonEliminarReserva
        botonEliminarReserva = new MiBoton("Eliminar Reserva");
        botonEliminarReserva.addActionListener(new OyenteBotonEliminarReserva());
        //TODO_Registrar el oyente al botón
        botonEliminarReserva.setVisible(false); //inicialmente se encuentra deshabiliado

        //Boton para "cerrar y limpiar" la reserva consultada
        //TODO_Declarar y crear el OyenteAceptar
        botonAceptar = new MiBoton("Aceptar");
        //TODO_Registrar el oyente al botón
        botonAceptar.addActionListener(new OyenteAceptar());
        botonAceptar.setVisible(false); //inicialmente se encuentra deshabiliado

        //Boton para realizar una nueva reserva
        //TODO_Declarar y crear el OyenteBotonCrearReserva
        botonAceptarReserva = new MiBoton("Reservar");
        //TODO_Registrar el oyente al botón
        botonAceptarReserva.addActionListener(new OyenteBotonCrearReserva());
        botonAceptarReserva.setVisible(false); //inicialmente se encunetra deshabiliado
        
        //Boton "abortar" la operación de reserva
        //TODO_Declarar y crear el OyenteCancelarReserva
        botonCancelar = new MiBoton("Cancelar");
        //TODO_Registrar el oyente al botón
        botonCancelar.addActionListener(new OyenteCancelarReserva());
        botonCancelar.setVisible(false); //inicialmente se encunetra deshabiliado

        // Agregar el JTextField al panel superior
        topPanelSup.add(new JLabel("DNI:"));
        topPanelSup.add(InputDni);
        // Agregar los botones al panel inferior
        topPanelInf.add(botonConsultar);
        topPanelInf.add(botonReservar);

        //agrego ambos paneles al panel superior
        topPanel.add(topPanelSup,BorderLayout.NORTH);
        topPanel.add(topPanelInf,BorderLayout.CENTER);
        topPanel.setBorder(new EmptyBorder(30, 0, 0, 0)); //Modifico margen superior

        //Crear panel con datos de la reserva
        datosPanel = new JPanel(new GridLayout(6,2));
        datosPanel.setVisible(false); //Inicialmente está no visible
        datosPanel.setOpaque(false);
        datosPanel.setBorder(new EmptyBorder(20, 30, 20, 20)); // Añade margenes en todos los lados
        crearEtiquetas(); //Creo todos los jlabel y jtextfield que van dentro del panel de datos

        //Agrego labels en panel datos reserva
        datosPanel.add(etiquetaNombre);
        datosPanel.add(etiquetaApellido);
        datosPanel.add(labelNombre);
        datosPanel.add(labelApellido);
        datosPanel.add(etiquetaDni);
        datosPanel.add(etiquetaCodTicket);
        datosPanel.add(labelDni);
        datosPanel.add(labelCodTicket);
        datosPanel.add(etiquetaUbicacion);
        JPanel aux = new JPanel();
        aux.setOpaque(false);        
        datosPanel.add(aux);
        datosPanel.add(labelUbicacion);
        
        //Panel para organizar los demás botones (EliminarReserva, Aceptar, Reservar y Cancelar)
        JPanel panelIzquierdoInferior = new JPanel(new FlowLayout());
        panelIzquierdoInferior.add(botonEliminarReserva);
        panelIzquierdoInferior.add(botonAceptar);
        panelIzquierdoInferior.add(botonAceptarReserva);
        panelIzquierdoInferior.add(botonCancelar);
        panelIzquierdoInferior.setOpaque(false);

        //Colocar los paneles en el panelIzquierdo
        panelIzquierdo.add(topPanel);
        panelIzquierdo.add(datosPanel);
        panelIzquierdo.add(panelIzquierdoInferior);

        // Panel superior (vacío-permite organizar mejor los componentes en pantalla)
        JPanel panelSuperior = new JPanel();
        panelSuperior.setPreferredSize(new Dimension(300, 200)); // Ajusta el tamaño según sea necesario
        panelSuperior.setOpaque(false);

        // Panel central (más alto) - Contiene el panel con los asientos
        JPanel panelCentral = new JPanel();
        panelCentral.setOpaque(false);

        //Panel de asientos
        panelButacas = new JPanel();
        panelButacas.setPreferredSize(new Dimension(120,300));
        panelButacas.setOpaque(false);
        panelButacas.setLayout(new GridLayout(15,5)); // se le establece un gridLayout con las medidas standar del tablero 
        inicializarBotones(); // inicializa cada uno de los botones de la matriz
        deshabilitarBotones(); //inicialmente los asientos estan deshabilitaods
        panelCentral.add(panelButacas); //agrego el panel de asiento al panel central que lo contiene

        panelDerecho.add(panelSuperior, BorderLayout.NORTH);
        panelDerecho.add(panelCentral, BorderLayout.CENTER);

        panelFondo.add(panelIzquierdo);
        panelFondo.add(panelDerecho);

        // Añadir los paneles al JLayeredPane
        layeredPane.add(panelImagenFondo, JLayeredPane.DEFAULT_LAYER);
        layeredPane.add(panelFondo, JLayeredPane.PALETTE_LAYER);
        this.add(layeredPane);
        this.setResizable(false);
    }

    //Método privado para crear las etiquetas iniciales, tipografías, colores, etc
    private void crearEtiquetas(){

        etiquetaDni = new JLabel("DNI");
        etiquetaDni.setFont(new Font("Arial", Font.BOLD, 14));
        etiquetaDni.setForeground(Color.black);

        etiquetaNombre = new JLabel("NOMBRE");
        etiquetaNombre.setFont(new Font("Arial", Font.BOLD, 14));
        etiquetaNombre.setForeground(Color.black);

        etiquetaApellido = new JLabel("APELLIDO");
        etiquetaApellido.setFont(new Font("Arial", Font.BOLD, 14));
        etiquetaApellido.setForeground(Color.black);

        etiquetaCodTicket = new JLabel("TICKET");
        etiquetaCodTicket.setFont(new Font("Arial", Font.BOLD, 14));
        etiquetaCodTicket.setForeground(Color.black);

        etiquetaUbicacion = new JLabel("UBICACION");
        etiquetaUbicacion.setFont(new Font("Arial", Font.BOLD, 14));
        etiquetaUbicacion.setForeground(Color.black);

        labelNombre = new JTextField();
        labelNombre.setFont(new Font("Arial", Font.PLAIN, 12));
        labelNombre.setForeground(Color.black);

        labelApellido = new JTextField();
        labelApellido.setFont(new Font("Arial", Font.PLAIN, 12));
        labelApellido.setForeground(Color.black);

        labelDni = new JTextField("");
        labelDni.setFont(new Font("Arial", Font.PLAIN, 12));
        labelDni.setForeground(Color.black);

        labelCodTicket = new JTextField();
        labelCodTicket.setFont(new Font("Arial", Font.PLAIN, 12));
        labelCodTicket.setForeground(Color.black);

        labelUbicacion = new JTextField();
        labelUbicacion.setFont(new Font("Arial", Font.PLAIN, 12));
        labelUbicacion.setForeground(Color.black);
    }

    //Método privado para deshabilitar todos los botones
    private void deshabilitarBotones(){      
        for(int i=0; i<botones.length;i++){
            for(int j=0; j<botones[0].length;j++){
                if(j!=botones[0].length/2){
                    botones[i][j].setEnabled(false);
                }
            }
        }       
    }

    //Método privado para actualizar los botones de acuerdo a las reservas
    private void habilitarBotones(){
        for(int i=0; i<botones.length;i++){
            for(int j=0; j<botones[0].length;j++){
                if(j!=botones[0].length/2){
                    if(logica.obtenerVuelo().consultarReserva(i, j)==null)
                        botones[i][j].setEnabled(true);
                    else
                        botones[i][j].setEnabled(false);
                }
            }
        }       
    }

    //Método privado para reiniciar ("limpiar") todos los campos ingresados por el usuario
    private void limpiarCamposDatos(){
        labelNombre.setText("");
        labelApellido.setText("");
        InputDni.setText("");
        labelCodTicket.setText("");
        labelUbicacion.setText("");
    }
    
    //TODO_implementar completo inicializarBotones
    //metodo que inicializa los botones que representan las butacas

    private void inicializarBotones() {
        // Crear la matriz de botones
        botones = new JButton[15][5];
        for(int i=0 ; i<15 ; i++)
            for(int j=0 ; j<5 ; j++) {
                if (j != 2) {
            // Por cada boton de la matriz:
            //crear el boton
                botones[i][j] = new JButton(new ImageIcon(getClass().getResource("asiento.png")));

            //modificar el color a blanco para que se vean mejor los iconos
                botones[i][j].setBackground(new Color(255, 255, 255));

            //setear el action command "i-j"
                botones[i][j].setActionCommand(i+"-"+j);
                
            //establecer su oyente
                botones[i][j].addActionListener(new OyenteBotonCelda());

            //habilitar el boton

            //setear el icono
                botones[i][j].setIcon(new ImageIcon(getClass().getResource("asiento.png")));

           //Agregar el boton al panel de butacas (panelButacas)
                panelButacas.add(botones[i][j]);
            }
            else {
                panelButacas.add(new JLabel(""));
            }

            //Tenga en cuenta que si el boton corresponde a la fila del pasillo (cant columnas/2),
            // se debe insertar un panel vacío (color blanco)
            
        }
    }

    //TODO_completar la implementación de  OyenteBotonCelda
    //Oyente de botones de butacas
    private class OyenteBotonCelda implements ActionListener{

        public void actionPerformed(ActionEvent e){
            // Obtengo el identificador del botón seleccionado

                String id = e.getActionCommand();
            // Obtengo número de fila del botón (i)
                String[] indices =id.split("-");
                int i = Integer.parseInt(indices[0]);
                
            // Obtengo número de columna del botón (j)
                int j = Integer.parseInt(indices[1]);

            // Si hay un botón seleccionado previamente, restablece su icono a "no elegido"
            if (prevI != -1 && prevJ != -1) {
                botones[prevI][prevJ].setIcon(new ImageIcon(getClass().getResource("asiento.png")));
                /* botones[prevI][prevJ].setEnabled(true);
                fila de mas */
            }

            // Actualiza el icono del botón actualmente seleccionado
                botones[i][j].setIcon(new ImageIcon(getClass().getResource("asientoSeleccionado.png")));

            // Actualiza la ubicación seleccionada y el label
                String ubicacionButaca = i + "-" + j;
                labelUbicacion.setText(ubicacionButaca);

            /* Guarda el índice del botón seleccionado actualmente como el nuevo "anterior".
            * Esto es porque el usuario puede modificar su elección de asiento múltiples 
            * veces antes de confirmar/abortar su reserva
             */
                prevI = i;
                prevJ = j;

        }
    }

    //TODO_implementar completo el OyenteBotonCelda
    //Oyente boton Consultar reserva
    private class OyenteBotonConsultar implements ActionListener{
        public void actionPerformed(ActionEvent e){

            //Deshabilito los botones de asientos para que el usuario no pueda seleccionarlos
                deshabilitarBotones();

            //Deshabilito los botones Consultar y Reservar
                botonReservar.setEnabled(false);
                botonConsultar.setEnabled(false);

            // Leer el DNI ingresado
                int dniIngresado = Integer.parseInt(InputDni.getText());

            //Consulto en la lógica si hay vuelos con el DNI ingresado
            //si hay reserva con el dni ingresado, seteo los datos de la reserva en pantalla.
            Reserva reserva = logica.obtenerVuelo().hayReservaConDni(dniIngresado);

                if(reserva != null) {
                // Actualizar el texto de los labels
                    labelNombre.setText(reserva.obtenerNombre());
                    labelApellido.setText(reserva.obtenerApellido());
                    InputDni.setText(String.valueOf(reserva.obtenerDni()));
                    labelCodTicket.setText(reserva.obtenerCodTicket());
                    labelUbicacion.setText(reserva.obtenerUbicacion());

                //Visibilizo el panel con datos de reservas
                    datosPanel.setVisible(true);

                //Deshabilito los campos para que el usuario no pueda modificarlos
                    labelNombre.setEnabled(false);
                    labelApellido.setEnabled(false);
                    InputDni.setEnabled(false);
                    labelCodTicket.setEnabled(false);
                    labelUbicacion.setEnabled(false);

                //Visibilizo los botones de Eliminar Reserva y Aceptar
                    panelIzquierdo.setVisible(true);
                    botonAceptar.setVisible(true);
                    botonEliminarReserva.setVisible(true);
            }
            else {
            //sino
                //muestro mensaje al usuario
                JOptionPane.showMessageDialog(null, "No se encontró una reserva con el DNI ingresado", 
                "ERROR", JOptionPane.ERROR_MESSAGE);
                InputDni.setText("");
                }
        }
    }

    //TODO_implementar completo el OyenteBotonReserva
    //Oyente boton Reservar
    private class OyenteBotonReserva implements ActionListener{
        public void actionPerformed(ActionEvent e){

            //Deshabilito los botones Consultar y Reservar
                botonReservar.setEnabled(false);
                botonConsultar.setEnabled(false);

            //Leer el DNI ingresado
                int dniIngresado = Integer.parseInt(InputDni.getText());

            //Consulto en la lógica si hay vuelos con el DNI ingresado            
                Reserva reserva = logica.obtenerVuelo().hayReservaConDni(dniIngresado);

            //si no hay reserva con el dni ingresado, seteo los datos de la reserva en pantalla.
                if(reserva==null) {
                //Habilito los botones de asientos para que el usuario no pueda seleccionar los ocupados
                    habilitarBotones();
                //Habilito los campos para que el usuario pueda modificarlos
                    labelNombre.setEnabled(true);
                    labelApellido.setEnabled(true);
                    labelUbicacion.setEnabled(false);
                    InputDni.setEnabled(false);
                //Visibilizo los botones de Eliminar Reserva y Aceptar
                    botonAceptarReserva.setVisible(true);
                    botonCancelar.setVisible(true);
                    
                //Visibilizo el panel con datos de reservas
                    datosPanel.setVisible(true);

                //El codigo de ticket no debe ser ingresado por el usuario
                    labelCodTicket.setVisible(false);
                    etiquetaCodTicket.setVisible(false);    

                //La ubicación se modifica sólo al seleccionar en la grilla de botones

                //Modifico el label del dni (el labelDni coincide con el dni ingresado)
                    labelDni.setEnabled(false);
                    
                /*
                 * Reinicio las posiciones del "último" asiento seleccionado por el usuario
                 * Esto es porque el usuario puede modificar su elección de butaca más de una vez
                 * antes de aceptar la reserva
                 */

                }

            //sino
            else
                {
                //muestro mensaje al usuario
                    JOptionPane.showMessageDialog(null, "Ya hay una reserva con el DNI ingresado", 
                    "ERROR", JOptionPane.ERROR_MESSAGE);
                //limpio el jTextField de dni
                    labelDni.setText("");
            }
        }
    }

    //Oyente "enter" en campo de dniInput
    private class OyenteTextField implements ActionListener{
        public void actionPerformed(ActionEvent e){
            

            String dni = InputDni.getText();
            char aux;
            boolean dniValido = true;

            for(int i=0 ; i<dni.length() && dniValido; i++) {
                aux = dni.charAt(i);
                dniValido = (aux<='9' && aux>='0');
            }

            if (!dniValido) {
                JOptionPane.showMessageDialog(null, "Error. El DNI ingresado no es válido. Por favor ingrese un DNI válido.", 
                "Dni inválido", JOptionPane.ERROR_MESSAGE);
                InputDni.setText("");
                }

            else {
            //Habilita los botones de Consultar y Reservar
                botonConsultar.setEnabled(true);
                botonReservar.setEnabled(true);
            //Copio el contenido de dniInput en el label de DNI
                labelDni.setText(InputDni.getText()); 
            }
        }
    }


    //TODO_implementar completo el OyenteBotonEliminarReserva
    //Oyente boton EliminarReserva
    private class OyenteBotonEliminarReserva implements ActionListener{
        public void actionPerformed(ActionEvent e){ 

            //Obtengo el dni de la reserva en pantalla
            int dniIngresado = Integer.parseInt(InputDni.getText());   

            //Obtengo la reserva eliminada
            //Obtengo la posicion del boton para setear el icono del boton a partir de la ubicacion de la reserva
            logica.obtenerVuelo().cancelarReservaConDni(dniIngresado);

            //Muestro un mensaje informativo
            JOptionPane.showMessageDialog(null, "La reserva ha sido cancelada", 
                "Atención", JOptionPane.PLAIN_MESSAGE);

            //Limpio todos los campos de datos 
            limpiarCamposDatos();

            //Oculto el panel de datos de la reserva y los botones (EliminarReserva y Aceptar)
            deshabilitarBotones();
            datosPanel.setVisible(false);
            botonAceptar.setVisible(false);
            botonEliminarReserva.setVisible(false);
            InputDni.setEnabled(true);
        }
    }

    //Oyente boton Aceptar (opcion Consultar)
    private class OyenteAceptar implements ActionListener{
        public void actionPerformed(ActionEvent e){

            /*Luego de consultar por una reserva, el usuario puede Aceptar 
            y se debe reiniciar la pantalla */

            //Oculto el panel de datos de la reserva y los botones correspondientes (EliminarReserva y Aceptar)
                datosPanel.setVisible(false);
                botonAceptar.setVisible(false);
                botonEliminarReserva.setVisible(false);
            //Limpio los JTextfield
                limpiarCamposDatos();
                InputDni.setText("");
                InputDni.setEnabled(true);
        }
    }

    /*Oyente para el boton de Cancelar en la seccion de "reserva".
    Permite "abortar" una operación de reserva*/
    private class OyenteCancelarReserva implements ActionListener{
        public void actionPerformed(ActionEvent e){

            //Al "abortar" la operación de reserva, limpio todos los campos
            limpiarCamposDatos();

            //Modifico el icono del ultimo asiento seleccionado
            if(prevI>=0 && prevJ>=0) //Si el usuario llegó a seleccionar el asiento
                botones[prevI][prevJ].setIcon(new ImageIcon(getClass().getResource("asiento.png")));
            
            //Reinicio los atributos
            prevI = -1;
            prevJ = -1;

            deshabilitarBotones();

            //Reinicio la pantalla para nueva consulta/reserva
            datosPanel.setVisible(false);
            botonCancelar.setVisible(false);
            botonAceptarReserva.setVisible(false);

            InputDni.setText("");
            InputDni.setEnabled(true);
        }
    }

    //TODO_implementar completo el OyenteBotonCrearReserva
    //Oyente boton Reservar
    private class OyenteBotonCrearReserva implements ActionListener{
        public void actionPerformed(ActionEvent e){

            //Primero obtengo todos los campos ingresados por el usuario 
                int dniIngresado = Integer.parseInt(InputDni.getText());          
                String nombre = labelNombre.getText();
                String apellido = labelApellido.getText();
                String ubicacion = labelUbicacion.getText();
                

                //Si el usuario ingreso todos los campos y seleccionó el asiento
                if(nombre.length()>0 && apellido.length()>0 && ubicacion.length()>0) {
                    String codTicket = nombre.charAt(0) +""+ apellido.charAt(0) +""+ labelDni.getText();
                    String[] indices =ubicacion.split("-");
                    int i = Integer.parseInt(indices[0]);
                    int j = Integer.parseInt(indices[1]);

                //realizo la reserva    
                    logica.obtenerVuelo().reservar(i, j, new Reserva(dniIngresado, nombre,
                    apellido, codTicket, ubicacion));
                //muestro un mensaje
                JOptionPane.showMessageDialog(null, "¡Creaste la reserva con éxito! Código del Ticker: " + codTicket, 
                "Atención", JOptionPane.PLAIN_MESSAGE);

                //Reinicio a la pantalla principal
                    deshabilitarBotones();
                    InputDni.setEnabled(true);
                    
                    labelNombre.setEnabled(false);
                    labelApellido.setEnabled(false);
                    labelUbicacion.setEnabled(false);

                //limpio los campos de datos y deshabilito los botones de los asientos
                    deshabilitarBotones();
                    limpiarCamposDatos();
                    InputDni.setText("");

                    datosPanel.setVisible(false);
                    botonAceptarReserva.setVisible(false);
                    botonCancelar.setVisible(false);

                }
            //sino le muestro un mensaje de error
            else
                JOptionPane.showMessageDialog(null, "Por favor, complete todos los datos de la reserva.", 
                "ERROR", JOptionPane.ERROR_MESSAGE);
                //muestro un mensaje     
            
        }  
    }
}


