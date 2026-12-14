// FUN_140030154 @ 140030154

ulonglong FUN_140030154(_locale_t param_1,longlong *param_2,int *param_3)

{
  byte bVar1;
  char cVar2;
  char *pcVar3;
  bool bVar4;
  byte bVar5;
  uint uVar6;
  uint uVar7;
  ulong *puVar8;
  ulonglong uVar9;
  byte *pbVar10;
  char cVar11;
  int iVar12;
  int *piVar13;
  int *piVar14;
  int *piVar15;
  char *pcVar16;
  byte bVar17;
  byte *pbVar18;
  int local_res10 [2];
  int *local_res18;
  int *local_res20;
  
  pbVar18 = (byte *)*param_2;
  local_res18 = param_3;
  if (pbVar18 == (byte *)0x0) {
    puVar8 = __doserrno();
    *puVar8 = 0x16;
    FUN_14002d030();
    return 7;
  }
  bVar5 = *pbVar18;
  *param_2 = (longlong)(pbVar18 + 1);
  local_res10[0] = CONCAT31(local_res10[0]._1_3_,bVar5);
  uVar6 = FUN_1400336fc((uint)bVar5,8,param_1);
  iVar12 = local_res10[0];
  while (local_res10[0]._1_3_ = (undefined3)((uint)iVar12 >> 8), uVar6 != 0) {
    bVar5 = *(byte *)*param_2;
    *param_2 = (longlong)((byte *)*param_2 + 1);
    local_res10[0] = CONCAT31(local_res10[0]._1_3_,bVar5);
    uVar6 = FUN_1400336fc((uint)bVar5,8,param_1);
    iVar12 = local_res10[0];
  }
  piVar13 = param_3 + 0xc2;
  *(bool *)piVar13 = bVar5 == 0x2d;
  if ((bVar5 == 0x2d) || (bVar5 == 0x2b)) {
    bVar5 = *(byte *)*param_2;
    *param_2 = (longlong)((byte *)*param_2 + 1);
    local_res10[0] = CONCAT31(local_res10[0]._1_3_,bVar5);
    iVar12 = local_res10[0];
  }
  local_res10[0] = iVar12;
  if ((bVar5 == 0x49) || (bVar5 == 0x69)) {
    uVar9 = FUN_1400305fc((char *)local_res10,param_2,(char *)pbVar18);
    return uVar9;
  }
  if ((bVar5 + 0xb2 & 0xdf) == 0) {
    uVar9 = FUN_140030740((char *)local_res10,param_2,(char *)pbVar18);
    return uVar9;
  }
  bVar17 = 0;
  if (bVar5 == 0x30) {
    pbVar10 = (byte *)*param_2;
    bVar1 = *pbVar10;
    *param_2 = (longlong)(pbVar10 + 1);
    if ((bVar1 + 0xa8 & 0xdf) == 0) {
      bVar5 = pbVar10[1];
      *param_2 = (longlong)(pbVar10 + 2);
      bVar17 = 1;
      pbVar18 = pbVar10;
    }
    else {
      *param_2 = (longlong)pbVar10;
      if ((bVar1 != 0) && (*pbVar10 != bVar1)) {
        puVar8 = __doserrno();
        *puVar8 = 0x16;
        FUN_14002d030();
      }
    }
  }
  local_res10[0] = 0;
  piVar14 = local_res18 + 2;
  bVar4 = false;
  if (bVar5 == 0x30) {
    bVar4 = true;
    do {
      bVar5 = *(byte *)*param_2;
      *param_2 = (longlong)((byte *)*param_2 + 1);
    } while (bVar5 == 0x30);
  }
  uVar6 = (-(uint)(bVar17 != 0) & 6) + 9;
  piVar15 = piVar14;
  while( true ) {
    if ((byte)(bVar5 - 0x30) < 10) {
      uVar7 = (int)(char)bVar5 - 0x30;
    }
    else if ((byte)(bVar5 + 0x9f) < 0x1a) {
      uVar7 = (int)(char)bVar5 - 0x57;
    }
    else if ((byte)(bVar5 + 0xbf) < 0x1a) {
      uVar7 = (int)(char)bVar5 - 0x37;
    }
    else {
      uVar7 = 0xffffffff;
    }
    if (uVar6 < uVar7) break;
    bVar4 = true;
    if (piVar15 != piVar13) {
      *(char *)piVar15 = (char)uVar7;
      piVar15 = (int *)((longlong)piVar15 + 1);
    }
    local_res10[0] = local_res10[0] + 1;
    bVar5 = *(byte *)*param_2;
    *param_2 = (longlong)((byte *)*param_2 + 1);
  }
  if (bVar5 == **(byte **)param_1->locinfo->ctype1_refcount) {
    bVar5 = *(byte *)*param_2;
    pbVar10 = (byte *)*param_2 + 1;
    *param_2 = (longlong)pbVar10;
    if ((piVar15 == piVar14) && (bVar5 == 0x30)) {
      bVar4 = true;
      do {
        bVar5 = *pbVar10;
        local_res10[0] = local_res10[0] + -1;
        pbVar10 = pbVar10 + 1;
        *param_2 = (longlong)pbVar10;
      } while (bVar5 == 0x30);
    }
    while( true ) {
      if (((char)bVar5 < '0') || ('9' < (char)bVar5)) {
        if ((byte)(bVar5 + 0x9f) < 0x1a) {
          uVar7 = (int)(char)bVar5 - 0x57;
        }
        else if ((byte)(bVar5 + 0xbf) < 0x1a) {
          uVar7 = (int)(char)bVar5 - 0x37;
        }
        else {
          uVar7 = 0xffffffff;
        }
      }
      else {
        uVar7 = (int)(char)bVar5 - 0x30;
      }
      if (uVar6 < uVar7) break;
      bVar4 = true;
      if (piVar15 != piVar13) {
        *(char *)piVar15 = (char)uVar7;
        piVar15 = (int *)((longlong)piVar15 + 1);
      }
      bVar5 = *(byte *)*param_2;
      *param_2 = (longlong)((byte *)*param_2 + 1);
    }
  }
  pbVar10 = (byte *)(*param_2 + -1);
  *param_2 = (longlong)pbVar10;
  local_res20 = piVar14;
  if (!bVar4) {
    if ((bVar5 != 0) && (*pbVar10 != bVar5)) {
      puVar8 = __doserrno();
      *puVar8 = 0x16;
      FUN_14002d030();
    }
    *param_2 = (longlong)pbVar18;
    if (bVar17 != 0) {
      return 2;
    }
    return 7;
  }
  if ((bVar5 != 0) && (*pbVar10 != bVar5)) {
    puVar8 = __doserrno();
    *puVar8 = 0x16;
    FUN_14002d030();
  }
  pcVar3 = (char *)*param_2;
  cVar11 = *pcVar3;
  pcVar16 = pcVar3 + 1;
  *param_2 = (longlong)pcVar16;
  if (cVar11 == 'E') {
LAB_140030424:
    bVar5 = bVar17 ^ 1;
  }
  else if (cVar11 == 'P') {
LAB_14003041f:
    bVar5 = bVar17;
  }
  else {
    if (cVar11 == 'e') goto LAB_140030424;
    bVar5 = 0;
    if (cVar11 == 'p') goto LAB_14003041f;
  }
  iVar12 = 0;
  if (bVar5 != 0) {
    cVar2 = *pcVar16;
    pcVar16 = pcVar3 + 2;
    *param_2 = (longlong)pcVar16;
    if ((cVar2 == '+') || (cVar11 = cVar2, cVar2 == '-')) {
      cVar11 = *pcVar16;
      pcVar16 = pcVar3 + 3;
      *param_2 = (longlong)pcVar16;
    }
    bVar4 = false;
    if (cVar11 != '0') goto LAB_14003047d;
    do {
      cVar11 = *pcVar16;
      pcVar16 = pcVar16 + 1;
      *param_2 = (longlong)pcVar16;
    } while (cVar11 == '0');
    while( true ) {
      bVar4 = true;
LAB_14003047d:
      if ((cVar11 < '0') || ('9' < cVar11)) {
        if ((byte)(cVar11 + 0x9fU) < 0x1a) {
          uVar6 = (int)cVar11 - 0x57;
        }
        else {
          if (0x19 < (byte)(cVar11 + 0xbfU)) goto LAB_1400304ce;
          uVar6 = (int)cVar11 - 0x37;
        }
      }
      else {
        uVar6 = (int)cVar11 - 0x30;
      }
      if (9 < uVar6) goto LAB_1400304ce;
      bVar4 = true;
      iVar12 = uVar6 + iVar12 * 10;
      if (0x1450 < iVar12) break;
      cVar11 = *pcVar16;
      pcVar16 = pcVar16 + 1;
      *param_2 = (longlong)pcVar16;
    }
    iVar12 = 0x1451;
LAB_1400304ce:
    do {
      if ((byte)(cVar11 - 0x30U) < 10) {
        uVar6 = (int)cVar11 - 0x30;
      }
      else if ((byte)(cVar11 + 0x9fU) < 0x1a) {
        uVar6 = (int)cVar11 - 0x57;
      }
      else {
        if (0x19 < (byte)(cVar11 + 0xbfU)) goto LAB_14003050b;
        uVar6 = (int)cVar11 - 0x37;
      }
      if (9 < uVar6) goto LAB_14003050b;
      cVar11 = *pcVar16;
      pcVar16 = pcVar16 + 1;
      *param_2 = (longlong)pcVar16;
    } while( true );
  }
LAB_140030541:
  *param_2 = (longlong)(pcVar16 + -1);
  if ((cVar11 != '\0') && (pcVar16[-1] != cVar11)) {
    puVar8 = __doserrno();
    *puVar8 = 0x16;
    FUN_14002d030();
  }
  if (piVar15 != piVar14) {
    do {
      piVar13 = (int *)((longlong)piVar15 + -1);
      if (*(char *)piVar13 != '\0') break;
      piVar15 = piVar13;
    } while (piVar13 != piVar14);
    if (piVar15 != piVar14) {
      if (0x1450 < iVar12) {
        return 9;
      }
      if (-0x1451 < iVar12) {
        iVar12 = iVar12 + ((-(uint)(bVar17 != 0) & 3) + 1) * local_res10[0];
        if (0x1450 < iVar12) {
          return 9;
        }
        if (-0x1451 < iVar12) {
          *local_res18 = iVar12;
          local_res18[1] = (int)piVar15 - (int)piVar14;
          return (ulonglong)bVar17;
        }
      }
      return 8;
    }
  }
  return 2;
LAB_14003050b:
  if (cVar2 == '-') {
    iVar12 = -iVar12;
  }
  if (!bVar4) {
    *param_2 = (longlong)(pcVar16 + -1);
    if ((cVar11 != '\0') && (pcVar16[-1] != cVar11)) {
      puVar8 = __doserrno();
      *puVar8 = 0x16;
      FUN_14002d030();
    }
    *param_2 = (longlong)pcVar3;
    pcVar16 = pcVar3 + 1;
    cVar11 = *pcVar3;
  }
  goto LAB_140030541;
}

