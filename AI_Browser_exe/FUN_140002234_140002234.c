// FUN_140002234 @ 140002234

undefined8 * FUN_140002234(longlong *param_1,undefined8 *param_2,undefined8 *param_3)

{
  longlong lVar1;
  byte bVar2;
  undefined8 *puVar3;
  
  lVar1 = *param_1;
  *(undefined4 *)(param_2 + 1) = 0;
  param_2[2] = lVar1;
  puVar3 = *(undefined8 **)(lVar1 + 8);
  *param_2 = puVar3;
  while (*(char *)((longlong)puVar3 + 0x19) == '\0') {
    *param_2 = puVar3;
    bVar2 = FUN_140003f74(puVar3 + 4,param_3);
    if (bVar2 == 0) {
      param_2[2] = puVar3;
      puVar3 = (undefined8 *)*puVar3;
    }
    else {
      puVar3 = (undefined8 *)puVar3[2];
    }
    *(uint *)(param_2 + 1) = (uint)(bVar2 == 0);
  }
  return param_2;
}

