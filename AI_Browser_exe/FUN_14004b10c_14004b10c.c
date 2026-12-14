// FUN_14004b10c @ 14004b10c

ulong FUN_14004b10c(short *param_1,longlong param_2,short *param_3,longlong param_4)

{
  short sVar1;
  ulong *puVar2;
  short *psVar3;
  longlong lVar4;
  longlong lVar5;
  ulong uVar6;
  
  uVar6 = 0;
  if (param_4 == 0) {
    if (param_1 == (short *)0x0) {
      if (param_2 == 0) {
        return 0;
      }
    }
    else {
LAB_14004b155:
      if (param_2 != 0) {
        psVar3 = param_1;
        lVar4 = param_2;
        if ((param_4 == 0) || (param_3 != (short *)0x0)) {
          do {
            if (*psVar3 == 0) {
              lVar5 = param_4;
              if (param_4 != -1) goto joined_r0x00014004b1a8;
              lVar5 = (longlong)param_3 - (longlong)psVar3;
              goto LAB_14004b18c;
            }
            lVar4 = lVar4 + -1;
            psVar3 = psVar3 + 1;
          } while (lVar4 != 0);
          *param_1 = 0;
        }
        else {
          *param_1 = 0;
        }
      }
    }
  }
  else if (param_1 != (short *)0x0) goto LAB_14004b155;
  puVar2 = __doserrno();
  uVar6 = 0x16;
  goto LAB_14004b138;
joined_r0x00014004b1a8:
  if (lVar5 == 0) goto LAB_14004b1ca;
  sVar1 = *param_3;
  param_3 = param_3 + 1;
  *psVar3 = sVar1;
  psVar3 = psVar3 + 1;
  if (sVar1 == 0) {
    return 0;
  }
  lVar4 = lVar4 + -1;
  if (lVar4 == 0) goto LAB_14004b1ca;
  lVar5 = lVar5 + -1;
  goto joined_r0x00014004b1a8;
LAB_14004b1ca:
  if (lVar5 == 0) {
    *psVar3 = 0;
  }
  goto LAB_14004b1d3;
  while (lVar4 = lVar4 + -1, lVar4 != 0) {
LAB_14004b18c:
    sVar1 = *(short *)(lVar5 + (longlong)psVar3);
    *psVar3 = sVar1;
    psVar3 = psVar3 + 1;
    if (sVar1 == 0) break;
  }
LAB_14004b1d3:
  if (lVar4 == 0) {
    if (param_4 == -1) {
      param_1[param_2 + -1] = 0;
      uVar6 = 0x50;
    }
    else {
      *param_1 = 0;
      puVar2 = __doserrno();
      uVar6 = 0x22;
LAB_14004b138:
      *puVar2 = uVar6;
      FUN_14002d030();
    }
  }
  return uVar6;
}

