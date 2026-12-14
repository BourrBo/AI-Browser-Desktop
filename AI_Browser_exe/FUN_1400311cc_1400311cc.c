// FUN_1400311cc @ 1400311cc

void FUN_1400311cc(uint *param_1,uint param_2,ulonglong param_3,byte param_4,undefined8 *param_5)

{
  sbyte sVar1;
  ulonglong uVar2;
  byte bVar3;
  ulonglong uVar4;
  int iVar5;
  uint uVar6;
  uint uVar7;
  uint uVar8;
  uint uVar9;
  ulonglong uVar10;
  byte bVar11;
  
  uVar8 = 0;
  iVar5 = (-(uint)(*(char *)(param_5 + 1) != '\0') & 0x1d) + 0x17;
  if (param_2 < 0x41) {
    if (*param_1 == 0) {
      uVar4 = 0;
    }
    else {
      uVar4 = (ulonglong)param_1[1];
      uVar8 = 0;
      if (1 < *param_1) {
        uVar8 = param_1[2];
      }
    }
    bVar11 = param_4 ^ 1;
    uVar4 = ((ulonglong)uVar8 << 0x20) + uVar4;
  }
  else {
    uVar7 = param_2 >> 5;
    uVar6 = uVar7 - 2;
    uVar8 = param_1[(ulonglong)uVar6 + 1];
    uVar9 = param_2 & 0x1f;
    uVar10 = 0;
    if (uVar9 == 0) {
      iVar5 = iVar5 + uVar6 * 0x20;
      uVar4 = CONCAT44(param_1[(ulonglong)(uVar7 - 1) + 1],uVar8);
      bVar11 = param_4 ^ 1;
      uVar8 = 0;
      if (uVar6 != 0) {
        do {
          uVar10 = 0;
          if (param_1[(ulonglong)uVar8 + 1] == 0) {
            uVar10 = (ulonglong)bVar11;
          }
          uVar8 = uVar8 + 1;
          bVar11 = (byte)uVar10;
        } while (uVar8 != uVar6);
      }
    }
    else {
      sVar1 = (sbyte)uVar9;
      iVar5 = uVar6 * 0x20 + uVar9 + iVar5;
      uVar9 = (1 << sVar1) - 1;
      uVar4 = ((ulonglong)param_1[(ulonglong)(uVar7 - 1) + 1] << (-sVar1 + 0x20U & 0x3f)) +
              ((ulonglong)(param_1[(ulonglong)uVar7 + 1] & uVar9) << (-sVar1 + 0x40U & 0x3f)) +
              (ulonglong)((~uVar9 & uVar8) >> sVar1);
      if ((param_4 != 0) || (bVar11 = 1, (uVar9 & uVar8) != 0)) {
        bVar11 = 0;
      }
      uVar2 = 0;
      if (uVar6 != 0) {
        do {
          uVar10 = uVar2;
          bVar3 = 0;
          if (param_1[uVar10 + 1] == 0) {
            bVar3 = bVar11;
          }
          bVar11 = bVar3;
          uVar8 = (int)uVar10 + 1;
          uVar2 = (ulonglong)uVar8;
        } while (uVar8 != uVar6);
      }
    }
    param_3 = CONCAT71((int7)(uVar10 >> 8),(char)param_3);
  }
  FUN_140030e20(uVar4,iVar5,param_3,bVar11,param_5);
  return;
}

