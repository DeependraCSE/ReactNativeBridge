import React from 'react'
import { View, Text, Button, NativeModules,Alert  } from 'react-native'
const { MyNativeModule } = NativeModules;
const AppIndex = () => {
  const getDevice = async () => {
    try {
      const deviceName = await MyNativeModule.getDeviceName();
      console.log(deviceName);

      Alert.alert(deviceName);
    } catch (e) {
      console.error(e);
    }
  };

  const getToast = async () => {
    try {
      const message = await MyNativeModule.displayToast("Hello from React Native!");
      console.log(message);
    } catch (e) {
      console.error(e);
    }
  };

  
  const zeroPerameterZeroReturn =  () => {
    try {
      MyNativeModule.zeroPerameterZeroReturn();
    } catch (e) {
      console.error(e);
    }
  };

  return (
    <View style={{flex: 1, justifyContent: 'center', alignItems: 'center'}}>
      <Text>React Native ↔ Kotlin Bridge</Text>
      <Button title="Get Device Name" onPress={getDevice} />
      <Button title="Show Toast" onPress={getToast} />
      <Button title="Zero Parameter Zero Return" onPress={zeroPerameterZeroReturn} />
    </View>
  );
}
export default AppIndex