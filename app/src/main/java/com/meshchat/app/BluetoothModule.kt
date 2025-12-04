package com.meshchat.app

import android.content.Context
import com.meshchat.bluetooth.*
import com.meshchat.data.IdentityManager
import com.meshchat.wifidirect.FileTransferService
import com.meshchat.wifidirect.WifiDirectManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object BluetoothModule {
    
    @Provides
    @Singleton
    fun provideBleScanner(@ApplicationContext context: Context): BleScanner = BleScanner(context)
    
    @Provides
    @Singleton
    fun provideBleAdvertiser(@ApplicationContext context: Context): BleAdvertiser = BleAdvertiser(context)
    
    @Provides
    @Singleton
    fun provideGattServer(@ApplicationContext context: Context): GattServer = GattServer(context)
    
    @Provides
    @Singleton
    fun provideGattClient(@ApplicationContext context: Context): GattClient = GattClient(context)
    
    @Provides
    @Singleton
    fun provideWifiDirectManager(@ApplicationContext context: Context): WifiDirectManager = WifiDirectManager(context)
    
    @Provides
    @Singleton
    fun provideFileTransferService(@ApplicationContext context: Context): FileTransferService = FileTransferService(context)
    
    @Provides
    @Singleton
    fun provideIdentityManager(@ApplicationContext context: Context): IdentityManager = IdentityManager(context)
}

