// FUN_140053233 @ 140053233

undefined8 FUN_140053233(undefined8 param_1,longlong param_2)

{
  undefined8 *puVar1;
  ulonglong uVar2;
  
  puVar1 = *(undefined8 **)(param_2 + 0x20);
  *puVar1 = 0;
  puVar1[1] = 0;
  puVar1[2] = 0;
  puVar1[3] = 0;
  uVar2 = FUN_14002d22c((undefined1 (*) [32])L"Unknown");
  FUN_140001934(puVar1,(undefined8 *)L"Unknown",uVar2);
  return 0;
}

