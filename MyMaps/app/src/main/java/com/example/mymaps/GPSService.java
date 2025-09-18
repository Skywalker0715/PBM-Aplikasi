package com.example.mymaps;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.IBinder;

public class GPSService extends Service implements LocationListener {
    private final Context _context;

    // cek apakah GPS aktif?
    boolean isGPSEnabled = false;

    private static final int REQUEST_CODE = 101;

    // cek network aktif?
    boolean isNetworkEnabled = false;
    boolean canGetLocation = false;

    Location location;
    double latitude;
    double longitude;

    //GPS Update ketika jarak sudah berubah lebih dari 10 meter
    private static final long MIN_JARAK_GPS_UPDATE = 3; //meter

    // GPS akan update pada waktu interval
    private static final long MIN_WAKTU_GPS_UPDATE = 1000 * 60 * 1; // 1 menit

    protected LocationManager locManager;

    public GPSService(Context context) {
        _context = context;
        getLocation();
    }

    @SuppressLint("MissingPermission")
    private Location getLocation() {
        try {
            locManager = (LocationManager) _context.getSystemService(LOCATION_SERVICE);

            // cek GPS status
            isGPSEnabled = locManager.isProviderEnabled(LocationManager.GPS_PROVIDER);

            // cek status koneksi
            isNetworkEnabled = locManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER);

            if (!isGPSEnabled && !isNetworkEnabled) {
                // tidak ada koneksi ke GPS dan jaringan
            } else {
                //bisa dapatkan lokasi
                canGetLocation = true;
            }

            // cek apakah koneksi internet bisa?
            if (isNetworkEnabled) {
                // ambil posisi berdasarkan Network
                locManager.requestLocationUpdates(
                        LocationManager.NETWORK_PROVIDER,
                        MIN_WAKTU_GPS_UPDATE,
                        MIN_JARAK_GPS_UPDATE,
                        this
                );

                if (locManager != null) {
                    // ambil posisi terakhir user menggunakan Network
                    location = locManager.getLastKnownLocation(LocationManager.NETWORK_PROVIDER);
                    // jika lokasi berhasil didapat
                    if (location != null) {
                        // ambil latitude
                        latitude = location.getLatitude();
                        // ambil longitude
                        longitude = location.getLongitude();
                    }
                }
            }

            // jika gps bisa digunakan
            if (isGPSEnabled) {
                if (location == null) {
                    // ambil posisi berdasar GPS
                    locManager.requestLocationUpdates(
                            LocationManager.GPS_PROVIDER,
                            MIN_WAKTU_GPS_UPDATE,
                            MIN_JARAK_GPS_UPDATE,
                            this
                    );

                    if (locManager != null) {
                        // Dapatkan posisi terakhir user menggunakan GPS
                        location = locManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);

                        // Jika lokasi berhasil didapat
                        if (location != null) {
                            // ambil latitude
                            latitude = location.getLatitude();
                            // ambil longitude
                            longitude = location.getLongitude();
                        }
                    }
                }
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
        return location;
    }

    @Override
    public void onLocationChanged(Location location){
        // TODO Auto-generated method stub
    }

    @Override
    public void onProviderDisabled(String provider){
        // TODO Auto-generated method stub
    }

    @Override
    public void onProviderEnabled(String provider){
        // TODO Auto-generated method stub
    }

    @Override
    public void onStatusChanged(String provider, int status, Bundle extras){
        // TODO Auto-generated method stub
    }

    @Override
    public IBinder onBind(Intent intent){
        // TODO Auto-generated method stub
        return null;
    }

    public double getLatitude(){
        if (location != null)
            latitude = location.getLatitude();
        return latitude;
    }

    public double getLongitude(){
        if (location != null)
            longitude = location.getLongitude();
        return longitude;
    }

    public boolean canGetLocation(){
        return this.canGetLocation;
    }
}