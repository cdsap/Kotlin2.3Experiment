package com.awesomeapp.networklogin.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.networklogin.Viewmodel112_1
import com.awesomeapp.networklogin.Activity112_2
import com.awesomeapp.networklogin.Activity112_3
import com.awesomeapp.networklogin.Fragment112_4
import com.awesomeapp.networklogin.Repository112_5
import com.awesomeapp.weathercontact.Api88_6
import com.awesomeapp.contactlogin.Api100_6
import com.awesomeapp.analyticscontact.Api72_6
import com.awesomeapp.mediacontact.Api96_6
import com.awesomeapp.notecontact.Api84_6
import com.awesomeapp.networklogin.Api112_6
import com.awesomeapp.networklogin.Model112_8
import com.awesomeapp.networklogin.Model112_9
import com.awesomeapp.networklogin.Activity112_10
import com.awesomeapp.networklogin.Model112_12
import com.awesomeapp.networklogin.Activity112_13
import com.awesomeapp.networklogin.Model112_15
import com.awesomeapp.networklogin.Activity112_16
import com.awesomeapp.networklogin.Model112_18
import com.awesomeapp.networklogin.Activity112_19

@Module
@InstallIn(SingletonComponent::class)
object Module_112 {
    @Provides
    @Singleton
    fun provideRepository112_5(
        api0: Api88_6 = Api88_6(),
        api1: Api100_6 = Api100_6(),
        api2: Api72_6 = Api72_6(),
        api3: Api96_6 = Api96_6(),
        api4: Api84_6 = Api84_6()
    ): Repository112_5 {
        return Repository112_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi112_6(): Api112_6 {
        return Api112_6()
    }
}