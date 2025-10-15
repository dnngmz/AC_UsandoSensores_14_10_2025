package com.example.ac_usandosensores_14_10_2025;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements SensorEventListener {

    TextView xCoor, yCoor, zCoor, estado, precision;
    TextView xCoor2, yCoor2, zCoor2, estado2, precision2;
    TextView xCoor3, yCoor3, zCoor3, estado3, precision3;
    SensorManager gestorSensores;
    Sensor acelerometro;
    Sensor giroscopio;
    Sensor magnetometro;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        xCoor = findViewById(R.id.xcoor);
        yCoor = findViewById(R.id.ycoor);
        zCoor = findViewById(R.id.zcoor);
        estado = findViewById(R.id.estado);
        precision = findViewById(R.id.precision);

        xCoor2 = findViewById(R.id.xcoor2);
        yCoor2 = findViewById(R.id.ycoor2);
        zCoor2 = findViewById(R.id.zcoor2);
        estado2 = findViewById(R.id.estado2);
        precision2 = findViewById(R.id.precision2);

        xCoor3 = findViewById(R.id.xcoor3);
        yCoor3 = findViewById(R.id.ycoor3);
        zCoor3 = findViewById(R.id.zcoor3);
        estado3 = findViewById(R.id.estado3);
        precision3 = findViewById(R.id.precision3);

        gestorSensores = (SensorManager) getSystemService(SENSOR_SERVICE);

        acelerometro = gestorSensores.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        giroscopio = gestorSensores.getDefaultSensor(Sensor.TYPE_GYROSCOPE);
        magnetometro = gestorSensores.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD);

        if (acelerometro != null) {
            gestorSensores.registerListener(this, acelerometro, SensorManager.SENSOR_DELAY_NORMAL);
        } else {
            Toast.makeText(this, "Tu dispositivo no tiene acelerómetro", Toast.LENGTH_LONG).show();
        }

        if (giroscopio != null) {
            gestorSensores.registerListener(this, giroscopio, SensorManager.SENSOR_DELAY_NORMAL);
        } else {
            Toast.makeText(this, "Tu dispositivo no tiene giroscopio", Toast.LENGTH_LONG).show();
        }

        if (magnetometro != null) {
            gestorSensores.registerListener(this, magnetometro, SensorManager.SENSOR_DELAY_NORMAL);
        } else {
            Toast.makeText(this, "Tu dispositivo no tiene magnetómetro", Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        if (event.sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
            float x = event.values[0];
            float y = event.values[1];
            float z = event.values[2];

            xCoor.setText(String.format("X: %.2f", x));
            yCoor.setText(String.format("Y: %.2f", y));
            zCoor.setText(String.format("Z: %.2f", z));

            // Detectar movimiento
            double magnitud = Math.sqrt(x * x + y * y + z * z);
            if (magnitud > 11) {
                estado.setText("¡Demasiado movimiento! Cuidado con el terremoto");
            } else if (magnitud < 9) {
                estado.setText("¡Estás inclinando mucho el teléfono!");
            } else {
                estado.setText("Todo estable. ¡Buen control de gravedad!");
            }
        } else if (event.sensor.getType() == Sensor.TYPE_GYROSCOPE) {
            float x = event.values[0];
            float y = event.values[1];
            float z = event.values[2];

            xCoor2.setText(String.format("X: %.2f", x));
            yCoor2.setText(String.format("Y: %.2f", y));
            zCoor2.setText(String.format("Z: %.2f", z));

            // Detectar movimiento
            double magnitud = Math.sqrt(x * x + y * y + z * z);
            if (magnitud > 2) {
                estado2.setText("Girando demasiado rápido!");
            } else if (magnitud > 0.5) {
                estado2.setText("Moviendo lentamente");
            } else {
                estado2.setText("Teléfono estable");
            }
        } else {
            float x = event.values[0];
            float y = event.values[1];
            float z = event.values[2];

            xCoor3.setText(String.format("X: %.2f", x));
            yCoor3.setText(String.format("Y: %.2f", y));
            zCoor3.setText(String.format("Z: %.2f", z));

            // Detectar movimiento
            double magnitud = Math.sqrt(x * x + y * y + z * z);
            if (magnitud > 70) {
                estado3.setText("Campo magnético fuerte");
            } else if (magnitud < 25) {
                estado3.setText("Campo magnético débil");
            } else {
                estado3.setText("Campo magnético normal");
            }
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
        String mensaje;
        switch (accuracy) {
            case SensorManager.SENSOR_STATUS_UNRELIABLE:
                mensaje = "Precisión baja: el sensor está confundido.";
                break;
            case SensorManager.SENSOR_STATUS_ACCURACY_LOW:
                mensaje = "Precisión baja: intenta no moverlo tanto.";
                break;
            case SensorManager.SENSOR_STATUS_ACCURACY_MEDIUM:
                mensaje = "Precisión media: ¡va mejorando!";
                break;
            case SensorManager.SENSOR_STATUS_ACCURACY_HIGH:
                mensaje = "Precisión alta: ¡perfecto!";
                break;
            default:
                mensaje = "Estado desconocido.";
        }
        if (sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
            precision.setText(mensaje);
        } else if (sensor.getType() == Sensor.TYPE_GYROSCOPE) {
            precision2.setText(mensaje);
        } else if (sensor.getType() == Sensor.TYPE_MAGNETIC_FIELD) {
            precision3.setText(mensaje);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (acelerometro != null)
            gestorSensores.registerListener(this, acelerometro, SensorManager.SENSOR_DELAY_NORMAL);
        if (giroscopio != null)
            gestorSensores.registerListener(this, giroscopio, SensorManager.SENSOR_DELAY_NORMAL);
        if (magnetometro != null)
            gestorSensores.registerListener(this, magnetometro, SensorManager.SENSOR_DELAY_NORMAL);
    }


    @Override
    protected void onPause() {
        super.onPause();
        gestorSensores.unregisterListener(this);
    }
}