<?xml version="1.0" encoding="utf-8"?>
<ScrollView xmlns:android="http://schemas.android.com/apk/res/android"
android:layout_width="match_parent"
android:layout_height="match_parent"
android:background="#E3F2FD">

<LinearLayout
android:orientation="vertical"
android:padding="16dp"
android:layout_width="match_parent"
android:layout_height="wrap_content">

<!-- Produit 1 -->
<LinearLayout
android:orientation="vertical"
android:padding="12dp"
android:background="#F0F0F0"
android:layout_marginBottom="12dp"
android:layout_width="match_parent"
android:layout_height="wrap_content">

<ImageView
android:layout_width="100dp"
android:layout_height="100dp"
android:src="@drawable/img"
android:layout_gravity="center"/>

<TextView
android:text="Produit 1 : Raquette de Plage Tennis"
android:textSize="18sp"
android:textStyle="bold"
android:layout_width="wrap_content"
android:layout_height="wrap_content" />

<Button
android:id="@+id/btnProduit1"
android:text="Acheter"
android:layout_marginTop="10dp"
android:layout_width="wrap_content"
android:layout_height="wrap_content" />
</LinearLayout>

<!-- Produit 2 -->
<LinearLayout
android:orientation="vertical"
android:padding="12dp"
android:background="#F0F0F0"
android:layout_marginBottom="12dp"
android:layout_width="match_parent"
android:layout_height="wrap_content">

<ImageView
android:layout_width="100dp"
android:layout_height="100dp"
android:src="@drawable/img"
android:layout_gravity="center"/>

<TextView
android:text="Produit 2 : Ballon de Gym"
android:textSize="18sp"
android:textStyle="bold"
android:layout_width="wrap_content"
android:layout_height="wrap_content" />

<Button
android:id="@+id/btnProduit2"
android:text="Acheter"
android:layout_marginTop="10dp"
android:layout_width="wrap_content"
android:layout_height="wrap_content" />
</LinearLayout>

<!-- Produit 3 -->
<LinearLayout
android:orientation="vertical"
android:padding="12dp"
android:background="#F0F0F0"
android:layout_marginBottom="12dp"
android:layout_width="match_parent"
android:layout_height="wrap_content">

<ImageView
android:layout_width="100dp"
android:layout_height="100dp"
android:src="@drawable/img"
android:layout_gravity="center"/>

<TextView
android:text="Produit 3 : Tapis Training"
android:textSize="18sp"
android:textStyle="bold"
android:layout_width="wrap_content"
android:layout_height="wrap_content" />

<Button
android:id="@+id/btnProduit3"
android:text="Acheter"
android:layout_marginTop="10dp"
android:layout_width="wrap_content"
android:layout_height="wrap_content" />
</LinearLayout>

</LinearLayout>
</ScrollView>