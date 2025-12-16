package com.awesomeapp.mediacontact.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.mediacontact.Viewmodel96_1
import com.awesomeapp.mediacontact.Activity96_2
import com.awesomeapp.mediacontact.Activity96_3
import com.awesomeapp.mediacontact.Fragment96_4
import com.awesomeapp.mediacontact.Repository96_5
import com.awesomeapp.notificationcontact.Api68_6
import com.awesomeapp.synccontact.Api64_6
import com.awesomeapp.postcontact.Api60_6
import com.awesomeapp.forecast.Api40_6
import com.awesomeapp.mediacontact.Api96_6
import com.awesomeapp.mediacontact.Usecase96_7
import com.awesomeapp.mediacontact.Model96_9
import com.awesomeapp.mediacontact.Model96_10
import com.awesomeapp.mediacontact.Activity96_11
import com.awesomeapp.mediacontact.Model96_13
import com.awesomeapp.mediacontact.Activity96_14
import com.awesomeapp.mediacontact.Model96_16
import com.awesomeapp.mediacontact.Activity96_17

@Module
@InstallIn(SingletonComponent::class)
object Module_96 {
    @Provides
    @Singleton
    fun provideRepository96_5(
        api0: Api68_6 = Api68_6(),
        api1: Api64_6 = Api64_6(),
        api2: Api60_6 = Api60_6(),
        api3: Api40_6 = Api40_6()
    ): Repository96_5 {
        return Repository96_5(api0, 
        api1, 
        api2, 
        api3)
    }

    @Provides
    @Singleton
    fun provideApi96_6(): Api96_6 {
        return Api96_6()
    }
}