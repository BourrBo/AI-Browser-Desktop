// FUN_14001f97c @ 14001f97c

undefined8 * FUN_14001f97c(undefined8 *param_1,longlong *param_2)

{
  longlong *plVar1;
  
  *param_1 = 0;
  param_1[1] = 0;
  param_1[2] = 0;
  FUN_140001be8(param_1,param_2[1] - *param_2 >> 5,param_2,param_2 + 1);
  param_1[3] = 0;
  param_1[4] = 0;
  param_1[5] = 0;
  param_1[6] = 0;
  plVar1 = param_2 + 3;
  if (7 < (ulonglong)param_2[6]) {
    plVar1 = (longlong *)param_2[3];
  }
  FUN_140001b00(param_1 + 3,plVar1,param_2[5]);
  param_1[7] = 0;
  param_1[8] = 0;
  param_1[9] = 0;
  param_1[10] = 0;
  plVar1 = param_2 + 7;
  if (7 < (ulonglong)param_2[10]) {
    plVar1 = (longlong *)param_2[7];
  }
  FUN_140001b00(param_1 + 7,plVar1,param_2[9]);
  param_1[0xb] = 0;
  param_1[0xc] = 0;
  param_1[0xd] = 0;
  param_1[0xe] = 0;
  plVar1 = param_2 + 0xb;
  if (7 < (ulonglong)param_2[0xe]) {
    plVar1 = (longlong *)param_2[0xb];
  }
  FUN_140001b00(param_1 + 0xb,plVar1,param_2[0xd]);
  param_1[0xf] = 0;
  param_1[0x10] = 0;
  param_1[0x11] = 0;
  param_1[0x12] = 0;
  plVar1 = param_2 + 0xf;
  if (7 < (ulonglong)param_2[0x12]) {
    plVar1 = (longlong *)param_2[0xf];
  }
  FUN_140001b00(param_1 + 0xf,plVar1,param_2[0x11]);
  plVar1 = param_2 + 0x13;
  param_1[0x13] = 0;
  param_1[0x14] = 0;
  param_1[0x15] = 0;
  param_1[0x16] = 0;
  if (7 < (ulonglong)param_2[0x16]) {
    plVar1 = (longlong *)*plVar1;
  }
  FUN_140001b00(param_1 + 0x13,plVar1,param_2[0x15]);
  param_1[0x17] = 0;
  param_1[0x18] = 0;
  param_1[0x19] = 0;
  FUN_140001be8(param_1 + 0x17,param_2[0x18] - param_2[0x17] >> 5,param_2 + 0x17,param_2 + 0x18);
  param_1[0x1a] = 0;
  param_1[0x1b] = 0;
  param_1[0x1c] = 0;
  FUN_140001be8(param_1 + 0x1a,param_2[0x1b] - param_2[0x1a] >> 5,param_2 + 0x1a,param_2 + 0x1b);
  *(char *)(param_1 + 0x1d) = (char)param_2[0x1d];
  param_1[0x1e] = param_2[0x1e];
  return param_1;
}

