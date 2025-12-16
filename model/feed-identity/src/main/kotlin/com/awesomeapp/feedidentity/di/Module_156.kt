package com.awesomeapp.feedidentity.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.feedidentity.Viewmodel156_1
import com.awesomeapp.feedidentity.Activity156_2
import com.awesomeapp.feedidentity.Activity156_3
import com.awesomeapp.feedidentity.Fragment156_4
import com.awesomeapp.feedidentity.Repository156_5
import com.awesomeapp.cartlogin.Api104_6
import com.awesomeapp.messagelogin.Api116_6
import com.awesomeapp.commentlogin.Api108_6
import com.awesomeapp.documentlogin.Api132_6
import com.awesomeapp.eventlogin.Api128_6
import com.awesomeapp.statuslogin.Api124_6
import com.awesomeapp.maplogin.Api136_6
import com.awesomeapp.networklogin.Api112_6
import com.awesomeapp.feedidentity.Api156_6
import com.awesomeapp.feedidentity.Model156_7
import com.awesomeapp.feedidentity.Activity156_8

@Module
@InstallIn(SingletonComponent::class)
object Module_156 {
    @Provides
    @Singleton
    fun provideRepository156_5(
        api0: Api104_6 = Api104_6(),
        api1: Api116_6 = Api116_6(),
        api2: Api108_6 = Api108_6(),
        api3: Api132_6 = Api132_6(),
        api4: Api128_6 = Api128_6(),
        api5: Api124_6 = Api124_6(),
        api6: Api136_6 = Api136_6(),
        api7: Api112_6 = Api112_6()
    ): Repository156_5 {
        return Repository156_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5, 
        api6, 
        api7)
    }

    @Provides
    @Singleton
    fun provideApi156_6(): Api156_6 {
        return Api156_6()
    }
}