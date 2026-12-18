package com.example.network.data.network

import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest

internal object SupaBase {
    val supabase: SupabaseClient = createSupabaseClient(
        supabaseUrl = "https://hnxjlnwvegwfmxyppksa.supabase.co",
        supabaseKey = "sb_publishable_GAaZ1ZFTH_GR2W__SFBSFw_IVbPxF9G"
    ){
        install(Auth)
        install(Postgrest)
    }
}
