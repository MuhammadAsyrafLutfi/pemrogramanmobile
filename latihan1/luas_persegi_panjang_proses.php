<?php

$p = $_POST['panjang'];
$l = $_POST['lebar'];

$luas = $p * $l;

echo "<h1>Menghitung Luas Persegi Panjang</h1>";
echo "Panjang : $p<br>";
echo "Lebar: $l<br>";
echo "Luasnya adalah: $luas<br>";

?>