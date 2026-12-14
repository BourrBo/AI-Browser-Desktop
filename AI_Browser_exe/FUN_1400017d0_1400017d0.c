// FUN_1400017d0 @ 1400017d0

undefined8 * FUN_1400017d0(undefined8 param_1,undefined8 param_2,undefined8 *param_3)

{
  undefined8 *puVar1;
  
  puVar1 = (undefined8 *)FUN_140026798(0x40);
  puVar1[4] = *param_3;
  puVar1[5] = 0;
  puVar1[6] = 0;
  puVar1[7] = 0;
  FUN_140001be8(puVar1 + 5,(longlong)(param_3[2] - param_3[1]) >> 5,param_3 + 1,param_3 + 2);
  *puVar1 = param_2;
  puVar1[1] = param_2;
  puVar1[2] = param_2;
  *(undefined2 *)(puVar1 + 3) = 0;
  return puVar1;
}

