// FUN_1400105c8 @ 1400105c8

byte * FUN_1400105c8(longlong param_1,byte *param_2,byte *param_3)

{
  ulonglong uVar1;
  
  if (param_2 != param_3) {
    do {
      uVar1 = FUN_1400253fc((uint)*param_2,(UINT *)(param_1 + 0x10));
      *param_2 = (byte)uVar1;
      param_2 = param_2 + 1;
    } while (param_2 != param_3);
  }
  return param_2;
}

