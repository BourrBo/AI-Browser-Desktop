// FUN_14004914c @ 14004914c

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

undefined8 FUN_14004914c(int param_1,longlong param_2)

{
  byte *pbVar1;
  byte bVar2;
  undefined2 uVar3;
  int iVar4;
  uint uVar5;
  BOOL BVar6;
  uint *puVar7;
  byte *pbVar8;
  undefined *puVar9;
  longlong lVar10;
  BYTE *pBVar11;
  ulonglong uVar12;
  byte *pbVar13;
  undefined2 *puVar14;
  undefined *puVar15;
  undefined *puVar16;
  undefined4 uVar17;
  undefined2 *puVar18;
  uint uVar19;
  byte *pbVar20;
  uint uVar21;
  undefined1 auStack_68 [32];
  _cpinfo local_48;
  ulonglong local_30;
  
  local_30 = DAT_140071348 ^ (ulonglong)auStack_68;
  uVar5 = getSystemCP(param_1);
  puVar15 = (undefined *)0x0;
  if (uVar5 == 0) {
LAB_1400493d9:
    FUN_140048b28(param_2);
    return 0;
  }
  puVar7 = &DAT_140071e70;
  uVar17 = 1;
  puVar9 = puVar15;
  do {
    if (*puVar7 == uVar5) {
      FUN_140028d10((undefined1 (*) [32])(param_2 + 0x18),0,0x101);
      pbVar20 = &DAT_140071e60;
      lVar10 = 4;
      pbVar8 = &DAT_140071e80 + (longlong)puVar9 * 0x30;
      do {
        bVar2 = *pbVar8;
        pbVar13 = pbVar8;
        while ((bVar2 != 0 && (pbVar13[1] != 0))) {
          bVar2 = *pbVar13;
          uVar21 = (uint)bVar2;
          if (bVar2 <= pbVar13[1]) {
            uVar19 = (uint)bVar2;
            do {
              uVar19 = uVar19 + 1;
              if (0x100 < uVar19) break;
              uVar21 = uVar21 + 1;
              pbVar1 = (byte *)((ulonglong)uVar19 + 0x18 + param_2);
              *pbVar1 = *pbVar1 | *pbVar20;
            } while (uVar21 <= pbVar13[1]);
          }
          pbVar13 = pbVar13 + 2;
          bVar2 = *pbVar13;
        }
        pbVar8 = pbVar8 + 8;
        pbVar20 = pbVar20 + 1;
        lVar10 = lVar10 + -1;
      } while (lVar10 != 0);
      *(uint *)(param_2 + 4) = uVar5;
      *(undefined4 *)(param_2 + 8) = 1;
      puVar16 = PTR_u_ja_JP_1400614c0;
      if (((uVar5 != 0x3a4) && (puVar16 = PTR_u_zh_CN_1400614c8, uVar5 != 0x3a8)) &&
         ((puVar16 = PTR_u_ko_KR_1400614d0, uVar5 != 0x3b5 && (puVar16 = puVar15, uVar5 == 0x3b6))))
      {
        puVar16 = PTR_u_zh_TW_1400614d8;
      }
      *(undefined **)(param_2 + 0x220) = puVar16;
      puVar18 = (undefined2 *)(&DAT_140071e74 + (longlong)puVar9 * 0x30);
      puVar14 = (undefined2 *)(param_2 + 0xc);
      lVar10 = 6;
      do {
        uVar3 = *puVar18;
        puVar18 = puVar18 + 1;
        *puVar14 = uVar3;
        puVar14 = puVar14 + 1;
        lVar10 = lVar10 + -1;
      } while (lVar10 != 0);
      goto LAB_1400493cf;
    }
    uVar21 = (int)puVar9 + 1;
    puVar9 = (undefined *)(ulonglong)uVar21;
    puVar7 = puVar7 + 0xc;
  } while (uVar21 < 5);
  if ((uVar5 == 65000) || (BVar6 = IsValidCodePage(uVar5 & 0xffff), BVar6 == 0)) {
    return 0xffffffff;
  }
  if (uVar5 == 0xfde9) {
    *(undefined8 *)(param_2 + 4) = 0xfde9;
    *(undefined8 *)(param_2 + 0x220) = 0;
    *(undefined4 *)(param_2 + 0x18) = 0;
    *(undefined2 *)(param_2 + 0x1c) = 0;
  }
  else {
    BVar6 = GetCPInfo(uVar5,&local_48);
    if (BVar6 == 0) {
      if (DAT_1400746b8 == 0) {
        return 0xffffffff;
      }
      goto LAB_1400493d9;
    }
    FUN_140028d10((undefined1 (*) [32])(param_2 + 0x18),0,0x101);
    *(uint *)(param_2 + 4) = uVar5;
    *(undefined8 *)(param_2 + 0x220) = 0;
    if (local_48.MaxCharSize == 2) {
      pBVar11 = local_48.LeadByte;
      while ((local_48.LeadByte[0] != 0 && (pBVar11[1] != 0))) {
        bVar2 = *pBVar11;
        if ((uint)bVar2 <= (uint)pBVar11[1]) {
          uVar5 = (uint)bVar2;
          uVar12 = (ulonglong)(((uint)pBVar11[1] - (uint)bVar2) + 1);
          do {
            uVar5 = uVar5 + 1;
            pbVar8 = (byte *)((ulonglong)uVar5 + 0x18 + param_2);
            *pbVar8 = *pbVar8 | 4;
            uVar12 = uVar12 - 1;
          } while (uVar12 != 0);
        }
        pBVar11 = pBVar11 + 2;
        local_48.LeadByte[0] = *pBVar11;
      }
      pbVar8 = (byte *)(param_2 + 0x1a);
      lVar10 = 0xfe;
      do {
        *pbVar8 = *pbVar8 | 8;
        pbVar8 = pbVar8 + 1;
        lVar10 = lVar10 + -1;
      } while (lVar10 != 0);
      iVar4 = *(int *)(param_2 + 4);
      puVar9 = PTR_u_ja_JP_1400614c0;
      if ((((iVar4 != 0x3a4) && (puVar9 = PTR_u_zh_CN_1400614c8, iVar4 != 0x3a8)) &&
          (puVar9 = PTR_u_ko_KR_1400614d0, iVar4 != 0x3b5)) &&
         (puVar9 = PTR_u_zh_TW_1400614d8, iVar4 != 0x3b6)) {
        puVar9 = puVar15;
      }
      *(undefined **)(param_2 + 0x220) = puVar9;
    }
    else {
      uVar17 = 0;
    }
    *(undefined4 *)(param_2 + 8) = uVar17;
  }
  puVar14 = (undefined2 *)(param_2 + 0xc);
  for (lVar10 = 6; lVar10 != 0; lVar10 = lVar10 + -1) {
    *puVar14 = 0;
    puVar14 = puVar14 + 1;
  }
LAB_1400493cf:
  FUN_140048bc0(param_2);
  return 0;
}

