package com.awesomeapp.gallerylogin.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.gallerylogin.Viewmodel144_1
import com.awesomeapp.gallerylogin.Activity144_2
import com.awesomeapp.gallerylogin.Activity144_3
import com.awesomeapp.gallerylogin.Fragment144_4
import com.awesomeapp.gallerylogin.Repository144_5
import com.awesomeapp.cartlogin.Api104_6
import com.awesomeapp.eventlogin.Api128_6
import com.awesomeapp.documentlogin.Api132_6
import com.awesomeapp.networklogin.Api112_6
import com.awesomeapp.messagelogin.Api116_6
import com.awesomeapp.gallerylogin.Api144_6
import com.awesomeapp.gallerylogin.Usecase144_7
import com.awesomeapp.gallerylogin.Model144_9
import com.awesomeapp.gallerylogin.Model144_10
import com.awesomeapp.gallerylogin.Activity144_11
import com.awesomeapp.gallerylogin.Model144_13
import com.awesomeapp.gallerylogin.Activity144_14
import com.awesomeapp.gallerylogin.Model144_16
import com.awesomeapp.gallerylogin.Activity144_17
import com.awesomeapp.gallerylogin.Model144_19
import com.awesomeapp.gallerylogin.Activity144_20
import com.awesomeapp.gallerylogin.Model144_22
import com.awesomeapp.gallerylogin.Activity144_23
import com.awesomeapp.gallerylogin.Model144_25
import com.awesomeapp.gallerylogin.Activity144_26
import com.awesomeapp.gallerylogin.Model144_28
import com.awesomeapp.gallerylogin.Activity144_29
import com.awesomeapp.gallerylogin.Model144_31
import com.awesomeapp.gallerylogin.Activity144_32

@Module
@InstallIn(SingletonComponent::class)
object Module_144 {
    @Provides
    @Singleton
    fun provideRepository144_5(
        api0: Api104_6 = Api104_6(),
        api1: Api128_6 = Api128_6(),
        api2: Api132_6 = Api132_6(),
        api3: Api112_6 = Api112_6(),
        api4: Api116_6 = Api116_6()
    ): Repository144_5 {
        return Repository144_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi144_6(): Api144_6 {
        return Api144_6()
    }
}