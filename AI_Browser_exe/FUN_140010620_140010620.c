// FUN_140010620 @ 140010620

byte * FUN_140010620(longlong param_1,byte *param_2,byte *param_3)

{
  ulonglong uVar1;
  
  if (param_2 != param_3) {
    do {
      uVar1 = FUN_140025b68((uint)*param_2,(UINT *)(param_1 + 0x10));
      *param_2 = (byte)uVar1;
      param_2 = param_2 + 1;
    } while (param_2 != param_3);
  }
  return param_2;
}

