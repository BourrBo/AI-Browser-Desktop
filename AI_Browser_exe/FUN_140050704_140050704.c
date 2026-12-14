// FUN_140050704 @ 140050704

undefined8 FUN_140050704(uint param_1,short *param_2,ulonglong param_3,uint param_4,char param_5)

{
  short *psVar1;
  short sVar2;
  ulonglong uVar3;
  ulong *puVar4;
  undefined8 uVar5;
  ulonglong uVar6;
  short *psVar7;
  short *psVar8;
  
  psVar7 = param_2;
  if (param_5 != '\0') {
    param_1 = -param_1;
    *param_2 = 0x2d;
    psVar7 = param_2 + 1;
  }
  uVar6 = (ulonglong)(param_5 != '\0');
  psVar1 = psVar7;
  do {
    psVar8 = psVar1;
    uVar3 = (ulonglong)param_1;
    param_1 = param_1 / param_4;
    sVar2 = 0x57;
    if ((uint)(uVar3 % (ulonglong)param_4) < 10) {
      sVar2 = 0x30;
    }
    uVar6 = uVar6 + 1;
    *psVar8 = sVar2 + (short)(uVar3 % (ulonglong)param_4);
  } while ((param_1 != 0) && (psVar1 = psVar8 + 1, uVar6 < param_3));
  if (uVar6 < param_3) {
    psVar8[1] = 0;
    do {
      sVar2 = *psVar8;
      *psVar8 = *psVar7;
      psVar8 = psVar8 + -1;
      *psVar7 = sVar2;
      psVar7 = psVar7 + 1;
    } while (psVar7 < psVar8);
    uVar5 = 0;
  }
  else {
    *param_2 = 0;
    puVar4 = __doserrno();
    *puVar4 = 0x22;
    FUN_14002d030();
    uVar5 = 0x22;
  }
  return uVar5;
}

