// FUN_14001cd0c @ 14001cd0c

ulonglong FUN_14001cd0c(longlong param_1,ulonglong param_2,ulonglong param_3,short *param_4,
                       ulonglong param_5)

{
  longlong lVar1;
  short *psVar2;
  short *psVar3;
  ulonglong uVar4;
  
  if ((param_5 <= param_2) && (param_3 <= param_2 - param_5)) {
    if (param_5 == 0) {
      return param_3;
    }
    for (psVar2 = (short *)(param_1 + param_3 * 2);
        lVar1 = (longlong)((param_1 + (param_2 - param_5) * 2 + 2) - (longlong)psVar2) >> 1,
        lVar1 != 0; psVar2 = psVar2 + 1) {
      while (*psVar2 != *param_4) {
        psVar2 = psVar2 + 1;
        lVar1 = lVar1 + -1;
        if (lVar1 == 0) {
          return 0xffffffffffffffff;
        }
      }
      if (psVar2 == (short *)0x0) {
        return 0xffffffffffffffff;
      }
      if (param_5 == 0) {
LAB_14001cd97:
        return (longlong)psVar2 - param_1 >> 1;
      }
      psVar3 = param_4;
      uVar4 = param_5;
      while (*(short *)(((longlong)psVar2 - (longlong)param_4) + (longlong)psVar3) == *psVar3) {
        psVar3 = psVar3 + 1;
        uVar4 = uVar4 - 1;
        if (uVar4 == 0) goto LAB_14001cd97;
      }
    }
  }
  return 0xffffffffffffffff;
}

