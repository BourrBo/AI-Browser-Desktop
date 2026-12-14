// FUN_14001f270 @ 14001f270

ulonglong FUN_14001f270(short *param_1,ulonglong param_2,ulonglong param_3,short *param_4,
                       ulonglong param_5)

{
  short *psVar1;
  short *psVar2;
  longlong lVar3;
  ulonglong uVar4;
  
  if (param_5 == 0) {
    if (param_2 < param_3) {
      param_3 = param_2;
    }
  }
  else {
    if (param_5 <= param_2) {
      if (param_2 - param_5 < param_3) {
        param_3 = param_2 - param_5;
      }
      psVar1 = param_1 + param_3;
      lVar3 = (longlong)psVar1 - (longlong)param_4;
      while( true ) {
        psVar2 = param_4;
        uVar4 = param_5;
        if (*psVar1 == *param_4) {
          while( true ) {
            if (uVar4 == 0) {
              return (longlong)psVar1 - (longlong)param_1 >> 1;
            }
            if (*(short *)(lVar3 + (longlong)psVar2) != *psVar2) break;
            psVar2 = psVar2 + 1;
            uVar4 = uVar4 - 1;
          }
        }
        if (psVar1 == param_1) break;
        psVar1 = psVar1 + -1;
        lVar3 = lVar3 + -2;
      }
    }
    param_3 = 0xffffffffffffffff;
  }
  return param_3;
}

