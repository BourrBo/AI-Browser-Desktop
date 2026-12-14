// FUN_14002b61c @ 14002b61c

uint * FUN_14002b61c(uint *param_1,longlong param_2,longlong param_3,uint param_4)

{
  byte *pbVar1;
  longlong lVar2;
  
  *(undefined1 *)(param_1 + 6) = 0;
  param_1[7] = 0;
  param_1[8] = 0;
  param_1[9] = 0;
  param_1[10] = 0;
  param_1[0xc] = 0;
  param_1[0xd] = 0;
  param_1[0xe] = 0;
  param_1[0xf] = 0;
  *(longlong *)(param_1 + 0x10) = param_3;
  param_1[0x12] = param_4;
  if (*(int *)(param_2 + 0xc) == 0) {
    *param_1 = 0;
  }
  else {
    pbVar1 = (byte *)(*(int *)(param_2 + 0xc) + param_3);
    *(byte **)(param_1 + 2) = pbVar1;
    lVar2 = (longlong)pbVar1 - (longlong)(char)(&DAT_140059588)[*pbVar1 & 0xf];
    *param_1 = *(uint *)(lVar2 + -4) >> ((&DAT_140059598)[*pbVar1 & 0xf] & 0x1f);
    *(longlong *)(param_1 + 2) = lVar2;
    *(longlong *)(param_1 + 4) = lVar2;
    FUN_14002bc08((longlong)param_1);
  }
  return param_1;
}

