// _CreateFrameInfo @ 140028ab0

/* Library Function - Single Match
    _CreateFrameInfo
   
   Library: Visual Studio 2019 Release */

undefined8 * _CreateFrameInfo(undefined8 *param_1,undefined8 param_2)

{
  longlong lVar1;
  undefined8 uVar2;
  
  *param_1 = param_2;
  lVar1 = FUN_1400294bc();
  if (param_1 < *(undefined8 **)(lVar1 + 0x58)) {
    lVar1 = FUN_1400294bc();
    uVar2 = *(undefined8 *)(lVar1 + 0x58);
  }
  else {
    uVar2 = 0;
  }
  param_1[1] = uVar2;
  lVar1 = FUN_1400294bc();
  *(undefined8 **)(lVar1 + 0x58) = param_1;
  return param_1;
}

