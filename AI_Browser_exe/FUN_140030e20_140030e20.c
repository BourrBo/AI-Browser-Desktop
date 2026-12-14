// FUN_140030e20 @ 140030e20

undefined8
FUN_140030e20(ulonglong param_1,int param_2,ulonglong param_3,char param_4,undefined8 *param_5)

{
  bool bVar1;
  byte bVar2;
  uint uVar3;
  int iVar4;
  byte bVar5;
  int iVar6;
  char cVar7;
  int iVar8;
  int iVar9;
  ulonglong uVar10;
  int iVar11;
  ulonglong uVar12;
  
  if (param_1 < 0x100000000) {
    iVar6 = 0x1f;
    uVar3 = (uint)param_1;
    if (uVar3 != 0) {
      for (; uVar3 >> iVar6 == 0; iVar6 = iVar6 + -1) {
      }
    }
    if (uVar3 == 0) {
      iVar6 = 0;
    }
    else {
      iVar6 = iVar6 + 1;
    }
  }
  else {
    iVar6 = 0x1f;
    uVar3 = (uint)(param_1 >> 0x20);
    if (uVar3 != 0) {
      for (; uVar3 >> iVar6 == 0; iVar6 = iVar6 + -1) {
      }
    }
    if (uVar3 == 0) {
      iVar6 = 0;
    }
    else {
      iVar6 = iVar6 + 1;
    }
    iVar6 = iVar6 + 0x20;
  }
  cVar7 = *(char *)(param_5 + 1);
  iVar6 = ((-(uint)(cVar7 != '\0') & 0x1d) + 0x18) - iVar6;
  iVar8 = param_2 - iVar6;
  iVar9 = (-(uint)(cVar7 != '\0') & 0x380) + 0x7f;
  iVar4 = (int)(param_3 & 0xff);
  if (iVar9 < iVar8) goto LAB_14003111a;
  bVar2 = (byte)param_3;
  if (iVar8 < (int)((-(uint)(cVar7 != '\0') & 0xfffffc80) - 0x7e)) {
    iVar11 = param_2 + -1 + iVar9;
    iVar8 = -iVar9;
    if (iVar11 < 0) {
      if ((uint)-iVar11 < 0x40) {
        bVar5 = (byte)-iVar11;
        uVar10 = 1L << (bVar5 - 1 & 0x3f);
        uVar12 = uVar10 & param_1;
        if ((param_4 == '\0') || ((param_1 & uVar10 - 1) != 0)) {
          bVar1 = true;
        }
        else {
          bVar1 = false;
        }
        if ((uVar12 != 0) || (bVar1)) {
          iVar9 = fegetround();
          if (iVar9 == 0) {
            if ((uVar12 == 0) || ((bVar2 = 1, !bVar1 && ((1L << (bVar5 & 0x3f) & param_1) == 0))))
            goto LAB_140030fa6;
          }
          else if (iVar9 != 0x100) {
            if (iVar9 != 0x200) goto LAB_140030fa6;
            bVar2 = bVar2 ^ 1;
          }
        }
        else {
LAB_140030fa6:
          bVar2 = 0;
        }
        param_1 = (param_1 >> (bVar5 & 0x3f)) + (ulonglong)bVar2;
      }
      else {
        param_1 = 0;
      }
      cVar7 = *(char *)(param_5 + 1);
      if (param_1 == 0) {
        if (cVar7 == '\0') {
          *(int *)*param_5 = iVar4 << 0x1f;
        }
        else {
          *(ulonglong *)*param_5 = param_3 << 0x3f;
        }
        return 2;
      }
      if ((-(ulonglong)(cVar7 != '\0') & 0xfffffff800000) + 0x7fffff < param_1) {
        iVar8 = ((param_2 - iVar11) - iVar6) + -1;
      }
      goto LAB_140031155;
    }
  }
  else {
    if (iVar6 < 0) {
      if ((uint)-iVar6 < 0x40) {
        bVar5 = (byte)-iVar6;
        uVar10 = 1L << (bVar5 - 1 & 0x3f);
        uVar12 = uVar10 & param_1;
        if ((param_4 == '\0') || ((param_1 & uVar10 - 1) != 0)) {
          bVar1 = true;
        }
        else {
          bVar1 = false;
        }
        if ((uVar12 != 0) || (bVar1)) {
          iVar6 = fegetround();
          if (iVar6 == 0) {
            if ((uVar12 == 0) || ((!bVar1 && ((1L << (bVar5 & 0x3f) & param_1) == 0))))
            goto LAB_1400310c7;
            bVar2 = 1;
          }
          else if (iVar6 != 0x100) {
            if (iVar6 != 0x200) goto LAB_1400310c7;
            bVar2 = bVar2 ^ 1;
          }
        }
        else {
LAB_1400310c7:
          bVar2 = 0;
        }
        param_1 = (param_1 >> (bVar5 & 0x3f)) + (ulonglong)bVar2;
      }
      else {
        param_1 = 0;
      }
      cVar7 = *(char *)(param_5 + 1);
      if ((-(ulonglong)(cVar7 != '\0') & 0x1fffffff000000) + 0xffffff < param_1) {
        param_1 = param_1 >> 1;
        iVar8 = iVar8 + 1;
        if ((int)((-(uint)(cVar7 != '\0') & 0x380) + 0x7f) < iVar8) {
LAB_14003111a:
          if (cVar7 == '\0') {
            *(uint *)*param_5 = iVar4 << 0x1f | 0x7f800000;
          }
          else {
            *(ulonglong *)*param_5 = param_3 << 0x3f | 0x7ff0000000000000;
          }
          return 3;
        }
      }
      goto LAB_140031155;
    }
    iVar11 = iVar6;
    if (iVar6 < 1) goto LAB_140031155;
  }
  param_1 = param_1 << ((byte)iVar11 & 0x3f);
LAB_140031155:
  uVar10 = (-(ulonglong)(cVar7 != '\0') & 0xfffffff800000) + 0x7fffff & param_1;
  if (cVar7 == '\0') {
    *(uint *)*param_5 =
         (iVar8 + 0x7f) * 0x800000 & 0x7f800000U | iVar4 << 0x1f | (uint)uVar10 & 0x7fffff;
  }
  else {
    *(ulonglong *)*param_5 =
         ((ulonglong)(iVar8 + 0x3ffU & 0x7ff) | (param_3 & 0xff) << 0xb) << 0x34 | uVar10;
  }
  return 0;
}

