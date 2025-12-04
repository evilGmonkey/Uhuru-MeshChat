package com.meshchat.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.meshchat.domain.model.Identity
import com.meshchat.util.PseudonymGenerator
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "identity")

@Singleton
class IdentityManager @Inject constructor(private val context: Context) {
    
    private object Keys {
        val PSEUDONYM = stringPreferencesKey("pseudonym")
        val IDENTITY_ID = stringPreferencesKey("identity_id")
        val DISPLAY_NAME = stringPreferencesKey("display_name")
    }
    
    val identity: Flow<Identity?> = context.dataStore.data.map { prefs ->
        val pseudonym = prefs[Keys.PSEUDONYM]
        val id = prefs[Keys.IDENTITY_ID]
        val displayName = prefs[Keys.DISPLAY_NAME]
        if (pseudonym != null && id != null) {
            Identity(id = id, pseudonym = pseudonym, displayName = displayName ?: pseudonym)
        } else null
    }
    
    suspend fun getOrCreateIdentity(): Identity {
        val existing = identity.first()
        if (existing != null) return existing
        
        val newIdentity = Identity(pseudonym = PseudonymGenerator.generate())
        saveIdentity(newIdentity)
        return newIdentity
    }
    
    suspend fun saveIdentity(identity: Identity) {
        context.dataStore.edit { prefs ->
            prefs[Keys.IDENTITY_ID] = identity.id
            prefs[Keys.PSEUDONYM] = identity.pseudonym
            prefs[Keys.DISPLAY_NAME] = identity.displayName
        }
    }
    
    suspend fun regenerateIdentity(): Identity {
        val newIdentity = Identity(pseudonym = PseudonymGenerator.generate())
        saveIdentity(newIdentity)
        return newIdentity
    }
    
    suspend fun clearIdentity() {
        context.dataStore.edit { it.clear() }
    }
}

