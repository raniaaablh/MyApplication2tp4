<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
android:orientation="vertical"
android:gravity="center"
android:padding="20dp"
android:background="#E8F5E9"
android:layout_width="match_parent"
android:layout_height="match_parent">

<!-- Image logo -->
<ImageView
android:layout_width="120dp"
android:layout_height="120dp"
android:src="@drawable/img"
android:layout_marginBottom="20dp" />

<!-- Titre -->
<TextView
android:text="Bienvenue STIC L2 SR 2025/2026"
android:textSize="24sp"
android:textStyle="bold"
android:gravity="center"
android:layout_marginBottom="30dp"
android:layout_width="wrap_content"
android:layout_height="wrap_content" />

<!-- Bouton principal -->
<Button
android:id="@+id/btnC"
android:text="Voir le Catalogue"
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:layout_marginBottom="15dp"/>

<!-- Élément supplémentaire 1 -->
<Button
android:id="@+id/btnSportifs"
android:text="Équipements Sportifs"
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:layout_marginBottom="15dp"/>

<!-- Élément supplémentaire 2 -->
<Button
android:id="@+id/btnConnectes"
android:text="Appareils Connectés"
android:layout_width="wrap_content"
android:layout_height="wrap_content"/>

</LinearLayout>