// FUN_140033260 @ 140033260

ulonglong FUN_140033260(uint *param_1,uint *param_2)

{
  ulonglong uVar1;
  ulonglong uVar2;
  uint *puVar3;
  uint uVar4;
  uint uVar5;
  ulonglong uVar6;
  longlong lVar7;
  int iVar8;
  longlong lVar9;
  int iVar10;
  uint uVar11;
  ulonglong uVar12;
  uint uVar13;
  uint uVar14;
  uint uVar15;
  ulonglong uVar16;
  ulonglong uVar17;
  uint uVar18;
  byte local_res8;
  uint local_res18;
  undefined8 local_238;
  ulonglong local_228;
  undefined1 local_214 [468];
  
  if ((*param_1 == 0) || (uVar4 = *param_2, uVar4 == 0)) {
    return 0;
  }
  uVar15 = *param_1 - 1;
  uVar16 = (ulonglong)uVar15;
  uVar14 = uVar4 - 1;
  if (uVar14 == 0) {
    uVar4 = param_2[1];
    uVar17 = (ulonglong)uVar4;
    uVar6 = 0;
    if (uVar4 == 1) {
      uVar4 = param_1[1];
      *param_1 = 0;
      memcpy_s(param_1 + 1,0x1cc,local_214,0);
      return (ulonglong)uVar4;
    }
    uVar1 = uVar6;
    if (uVar15 != 0) {
      while (uVar15 != 0xffffffff) {
        lVar7 = uVar16 + 1;
        uVar15 = (int)uVar16 - 1;
        uVar16 = (ulonglong)uVar15;
        uVar12 = (ulonglong)param_1[lVar7] | uVar6 << 0x20;
        uVar6 = uVar12 % uVar17;
        uVar1 = (uVar1 << 0x20) + (uVar12 / uVar17 & 0xffffffff);
      }
      *param_1 = 0;
      memcpy_s(param_1 + 1,0x1cc,local_214,0);
      param_1[1] = (uint)uVar6;
      param_1[2] = 0;
      *param_1 = 1;
      return uVar1;
    }
    uVar14 = param_1[1];
    *param_1 = 0;
    memcpy_s(param_1 + 1,0x1cc,local_214,0);
    uVar4 = uVar14 % uVar4;
    param_1[1] = uVar4;
    *param_1 = (uint)(uVar4 != 0);
    return uVar14 / uVar17;
  }
  if (uVar15 < uVar14) {
    return 0;
  }
  lVar7 = (longlong)(int)uVar15;
  iVar10 = uVar15 - uVar14;
  lVar9 = (longlong)iVar10;
  if (lVar9 <= lVar7) {
    puVar3 = param_1 + lVar7 + 1;
    uVar13 = uVar15;
    do {
      if (*(uint *)((longlong)param_2 + (lVar9 * -4 - (longlong)param_1) + (longlong)puVar3) !=
          *puVar3) {
        if (param_1[(longlong)(int)uVar13 + 1] <= param_2[(longlong)(int)(uVar13 - iVar10) + 1])
        goto LAB_140033404;
        break;
      }
      uVar13 = uVar13 - 1;
      lVar7 = lVar7 + -1;
      puVar3 = puVar3 + -1;
    } while (lVar9 <= lVar7);
  }
  iVar10 = iVar10 + 1;
LAB_140033404:
  if (iVar10 == 0) {
    return 0;
  }
  uVar14 = param_2[(ulonglong)uVar14 + 1];
  local_res18 = param_2[(ulonglong)(uVar4 - 2) + 1];
  uVar13 = 0;
  uVar6 = 0;
  iVar8 = 0x1f;
  if (uVar14 != 0) {
    for (; uVar14 >> iVar8 == 0; iVar8 = iVar8 + -1) {
    }
  }
  if (uVar14 == 0) {
    iVar8 = 0x20;
    local_res8 = 0;
  }
  else {
    iVar8 = 0x1f - iVar8;
    local_res8 = 0x20 - (char)iVar8;
    if (iVar8 == 0) goto LAB_140033494;
  }
  uVar5 = local_res18 >> (local_res8 & 0x1f);
  local_res18 = local_res18 << ((byte)iVar8 & 0x1f);
  uVar14 = uVar5 | uVar14 << ((byte)iVar8 & 0x1f);
  if (2 < uVar4) {
    local_res18 = local_res18 | param_2[(ulonglong)(uVar4 - 3) + 1] >> (local_res8 & 0x1f);
  }
LAB_140033494:
  iVar10 = iVar10 + -1;
  local_228 = 0;
  uVar17 = uVar6;
  if (-1 < iVar10) {
    uVar1 = (ulonglong)uVar14;
    uVar14 = iVar10 + uVar4;
    do {
      uVar15 = uVar13;
      if (uVar14 <= (uint)uVar16) {
        uVar15 = param_1[(ulonglong)uVar14 + 1];
      }
      uVar5 = param_1[(ulonglong)(uVar14 - 2) + 1];
      uVar17 = (ulonglong)uVar5;
      local_238 = CONCAT44(uVar15,param_1[(ulonglong)(uVar14 - 1) + 1]);
      if (iVar8 != 0) {
        local_238 = (ulonglong)(uVar5 >> (local_res8 & 0x3f)) | local_238 << ((byte)iVar8 & 0x3f);
        uVar5 = uVar5 << ((byte)iVar8 & 0x1f);
        uVar17 = (ulonglong)uVar5;
        if (2 < uVar14) {
          uVar17 = (ulonglong)(uVar5 | param_1[(ulonglong)(uVar14 - 3) + 1] >> (local_res8 & 0x1f));
        }
      }
      uVar12 = local_238 / uVar1;
      local_238 = local_238 % uVar1;
      if (0xffffffff < uVar12) {
        lVar7 = uVar12 - 0xffffffff;
        uVar12 = 0xffffffff;
        local_238 = local_238 + lVar7 * uVar1;
      }
      if (local_238 < 0x100000000) {
        uVar2 = local_res18 * uVar12;
        do {
          if (uVar2 <= (local_238 << 0x20 | uVar17)) break;
          uVar12 = uVar12 - 1;
          uVar2 = uVar2 - local_res18;
          local_238 = local_238 + uVar1;
        } while (local_238 < 0x100000000);
      }
      if (uVar12 != 0) {
        uVar16 = uVar6;
        uVar5 = uVar13;
        puVar3 = param_2;
        if (uVar4 != 0) {
          do {
            uVar16 = uVar16 + puVar3[1] * uVar12;
            uVar17 = uVar16 >> 0x20;
            uVar11 = (uint)uVar16;
            uVar16 = uVar17 + 1;
            if (uVar11 <= param_1[(ulonglong)(uVar5 + iVar10) + 1]) {
              uVar16 = uVar17;
            }
            uVar18 = uVar5 + 1;
            param_1[(ulonglong)(uVar5 + iVar10) + 1] =
                 param_1[(ulonglong)(uVar5 + iVar10) + 1] - uVar11;
            uVar5 = uVar18;
            puVar3 = puVar3 + 1;
          } while (uVar18 < uVar4);
        }
        if (uVar15 < uVar16) {
          uVar16 = uVar6;
          uVar15 = uVar13;
          puVar3 = param_2;
          if (uVar4 != 0) {
            do {
              uVar5 = uVar15 + 1;
              uVar16 = uVar16 + puVar3[1] + (ulonglong)param_1[(ulonglong)(uVar15 + iVar10) + 1];
              param_1[(ulonglong)(uVar15 + iVar10) + 1] = (uint)uVar16;
              uVar16 = uVar16 >> 0x20;
              uVar15 = uVar5;
              puVar3 = puVar3 + 1;
            } while (uVar5 < uVar4);
          }
          uVar12 = uVar12 - 1;
        }
        uVar16 = (ulonglong)(uVar14 - 1);
      }
      uVar15 = (uint)uVar16;
      uVar14 = uVar14 - 1;
      uVar17 = (local_228 << 0x20) + (uVar12 & 0xffffffff);
      iVar10 = iVar10 + -1;
      local_228 = uVar17;
    } while (-1 < iVar10);
  }
  uVar15 = uVar15 + 1;
  uVar4 = uVar15;
  if (uVar15 < *param_1) {
    do {
      uVar16 = (ulonglong)uVar4;
      uVar4 = uVar4 + 1;
      param_1[uVar16 + 1] = 0;
    } while (uVar4 < *param_1);
  }
  *param_1 = uVar15;
  while( true ) {
    if (uVar15 == 0) {
      return uVar17;
    }
    uVar15 = uVar15 - 1;
    if (param_1[(ulonglong)uVar15 + 1] != 0) break;
    *param_1 = uVar15;
  }
  return uVar17;
}

