package com.example.personajevestir;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity
{
    private LinearLayout carga1, carga2, carga3;
    private ImageView imgPrenda1, imgPrenda2, imgPrenda3;
    private ProgressBar progressBar1, progressBar2, progressBar3;
    private TextView tvProgress1, tvProgress2, tvProgress3;
    private Button btnPrenda1, btnPrenda2, btnPrenda3;
    private boolean estado;
    private boolean prenda1Puesta, prenda2Puesta, prenda3Puesta;
    private Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        btnPrenda1 = findViewById(R.id.btnPrenda1);
        btnPrenda2 = findViewById(R.id.btnPrenda2);
        btnPrenda3 = findViewById(R.id.btnPrenda3);

        tvProgress1 = findViewById(R.id.tvProgress);
        tvProgress2 = findViewById(R.id.tvProgress2);
        tvProgress3 = findViewById(R.id.tvProgress3);

        progressBar1 = findViewById(R.id.progBarPrenda1);
        progressBar2 = findViewById(R.id.progBarPrenda2);
        progressBar3 = findViewById(R.id.progBarPrenda3);

        imgPrenda1 = findViewById(R.id.imgPrenda1);
        imgPrenda2 = findViewById(R.id.imgPrenda2);
        imgPrenda3 = findViewById(R.id.imgPrenda3);

        carga1 = findViewById(R.id.llCarga1);
        carga2 = findViewById(R.id.llCarga2);
        carga3 = findViewById(R.id.llCarga3);

        // Inicializar estados de las prendas
        prenda1Puesta = false;
        prenda2Puesta = false;
        prenda3Puesta = false;

        // Configurar texto inicial de los botones
        btnPrenda1.setText("Poner Prenda 1");
        btnPrenda2.setText("Poner Prenda 2");
        btnPrenda3.setText("Poner Prenda 3");

        btnPrenda1.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if (estado) return;
                estado = true;

                carga1.setVisibility(View.VISIBLE);
                progressBar1.setProgress(0);
                tvProgress1.setText(R.string.tv_iniciando_descarga);

                Thread thread = new Thread()
                {
                    @Override
                    public void run()
                    {
                        try
                        {
                            for (int i = 1; i <= 100; i++)
                            {
                                Thread.sleep(100);
                                int progress = i;

                                handler.post(new Runnable()
                                {
                                    @Override
                                    public void run()
                                    {
                                        progressBar1.setProgress(progress);
                                        tvProgress1.setText("Cambiando " + progress + "%");
                                    }
                                });
                            }

                            handler.post(new Runnable()
                            {
                                @Override
                                public void run()
                                {
                                    tvProgress1.setText(R.string.descarga_completa);
                                    progressBar1.setProgress(100);
                                    // Alternar visibilidad de la prenda y texto del botón
                                    prenda1Puesta = !prenda1Puesta;
                                    imgPrenda1.setVisibility(prenda1Puesta ? View.VISIBLE : View.GONE);
                                    btnPrenda1.setText(prenda1Puesta ? "Quitar Prenda 1" : "Poner Prenda 1");
                                    carga1.setVisibility(View.GONE);
                                    estado = false;
                                }
                            });

                        } catch (InterruptedException e)
                        {
                            e.printStackTrace();
                        }
                    }
                };
                thread.start();
            }
        });

        btnPrenda2.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if (estado) return;
                estado = true;

                carga2.setVisibility(View.VISIBLE);
                progressBar2.setProgress(0);
                tvProgress2.setText(R.string.tv_iniciando_descarga);

                Thread thread = new Thread()
                {
                    @Override
                    public void run()
                    {
                        try
                        {
                            for (int i = 1; i <= 100; i++)
                            {
                                Thread.sleep(100);
                                int progress = i;

                                handler.post(new Runnable()
                                {
                                    @Override
                                    public void run()
                                    {
                                        progressBar2.setProgress(progress);
                                        tvProgress2.setText("Cambiando " + progress + "%");
                                    }
                                });
                            }

                            handler.post(new Runnable()
                            {
                                @Override
                                public void run()
                                {
                                    tvProgress2.setText(R.string.descarga_completa);
                                    progressBar2.setProgress(100);
                                    // Alternar visibilidad de la prenda y texto del botón
                                    prenda2Puesta = !prenda2Puesta;
                                    imgPrenda2.setVisibility(prenda2Puesta ? View.VISIBLE : View.GONE);
                                    btnPrenda2.setText(prenda2Puesta ? "Quitar Prenda 2" : "Poner Prenda 2");
                                    carga2.setVisibility(View.GONE);
                                    estado = false;
                                }
                            });

                        } catch (InterruptedException e)
                        {
                            e.printStackTrace();
                        }
                    }
                };
                thread.start();
            }
        });

        btnPrenda3.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if (estado) return;
                estado = true;

                carga3.setVisibility(View.VISIBLE);
                progressBar3.setProgress(0);
                tvProgress3.setText(R.string.tv_iniciando_descarga);

                Thread thread = new Thread()
                {
                    @Override
                    public void run()
                    {
                        try
                        {
                            for (int i = 1; i <= 100; i++)
                            {
                                Thread.sleep(100);
                                int progress = i;

                                handler.post(new Runnable()
                                {
                                    @Override
                                    public void run()
                                    {
                                        progressBar3.setProgress(progress);
                                        tvProgress3.setText("Cambiando " + progress + "%");
                                    }
                                });
                            }

                            handler.post(new Runnable()
                            {
                                @Override
                                public void run()
                                {
                                    tvProgress3.setText(R.string.descarga_completa);
                                    progressBar3.setProgress(100);
                                    // Alternar visibilidad de la prenda y texto del botón
                                    prenda3Puesta = !prenda3Puesta;
                                    imgPrenda3.setVisibility(prenda3Puesta ? View.VISIBLE : View.GONE);
                                    btnPrenda3.setText(prenda3Puesta ? "Quitar Prenda 3" : "Poner Prenda 3");
                                    carga3.setVisibility(View.GONE);
                                    estado = false;
                                }
                            });

                        } catch (InterruptedException e)
                        {
                            e.printStackTrace();
                        }
                    }
                };
                thread.start();
            }
        });
    }
}