// FUN_1400187dc @ 1400187dc

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

longlong FUN_1400187dc(ushort *param_1,longlong param_2,ulonglong param_3,ushort *param_4,
                      longlong param_5)

{
  ushort *puVar1;
  longlong lVar2;
  ushort *puVar3;
  undefined1 auStack_148 [32];
  char local_128 [256];
  ulonglong local_28;
  
  local_28 = DAT_140071348 ^ (ulonglong)auStack_148;
  if (param_2 == 0) {
LAB_1400188df:
    lVar2 = -1;
  }
  else {
    FUN_140028d10((undefined1 (*) [32])local_128,0,0x100);
    for (puVar1 = param_4; puVar1 != param_4 + param_5; puVar1 = puVar1 + 1) {
      if (0xff < *puVar1) {
        if (param_2 - 1U < param_3) {
          param_3 = param_2 - 1U;
        }
        puVar1 = param_1 + param_3;
        if (param_5 != 0) goto LAB_1400188a2;
        goto LAB_1400188b6;
      }
      local_128[(byte)*puVar1] = '\x01';
    }
    if (param_2 - 1U < param_3) {
      param_3 = param_2 - 1U;
    }
    puVar1 = param_1 + param_3;
    while ((*puVar1 < 0x100 && (local_128[*puVar1] != '\0'))) {
      if (puVar1 == param_1) goto LAB_1400188df;
      puVar1 = puVar1 + -1;
    }
    lVar2 = (longlong)puVar1 - (longlong)param_1 >> 1;
  }
  return lVar2;
LAB_1400188a2:
  puVar3 = param_4;
  lVar2 = param_5;
  while (*puVar3 != *puVar1) {
    puVar3 = puVar3 + 1;
    lVar2 = lVar2 + -1;
    if (lVar2 == 0) goto LAB_1400188b6;
  }
  if (puVar3 == (ushort *)0x0) {
LAB_1400188b6:
    return (longlong)puVar1 - (longlong)param_1 >> 1;
  }
  if (puVar1 == param_1) goto LAB_1400188df;
  puVar1 = puVar1 + -1;
  goto LAB_1400188a2;
}

