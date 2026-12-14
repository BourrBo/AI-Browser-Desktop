// FUN_1400386f4 @ 1400386f4

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

ulonglong FUN_1400386f4(ulonglong *param_1)

{
  ulonglong *puVar1;
  ulonglong *puVar2;
  char cVar3;
  WCHAR WVar4;
  bool bVar5;
  ulonglong uVar6;
  uint uVar7;
  ulonglong uVar8;
  ulonglong uVar9;
  undefined4 extraout_var;
  byte bVar10;
  int iVar11;
  longlong lVar12;
  byte bVar13;
  int iVar14;
  WCHAR *pWVar15;
  int iVar16;
  undefined1 auStackY_78 [32];
  undefined4 local_48;
  byte local_44 [12];
  ulonglong local_38;
  
  uVar8 = DAT_140071348 ^ (ulonglong)auStackY_78;
  cVar3 = *(char *)((longlong)param_1 + 0x39);
  bVar13 = 0x78;
  local_38 = uVar8;
  if (cVar3 < 'e') {
    if (cVar3 == 'd') {
LAB_1400387bd:
      *(uint *)(param_1 + 5) = (uint)param_1[5] | 0x10;
LAB_1400387c1:
      uVar8 = FUN_140036664((longlong)param_1,0);
    }
    else if (cVar3 < 'T') {
      if (cVar3 == 'S') {
LAB_140038800:
        uVar8 = FUN_140039b9c((longlong)param_1);
      }
      else {
        if (cVar3 != 'A') {
          if (cVar3 == 'C') {
LAB_140038780:
            uVar8 = FUN_14003994c((longlong)param_1);
            goto LAB_14003881c;
          }
          if (((cVar3 != 'E') && (cVar3 != 'F')) && (cVar3 != 'G')) goto LAB_140038820;
        }
LAB_14003875a:
        uVar8 = FUN_140039490(param_1);
      }
    }
    else {
      if (cVar3 == 'X') goto LAB_140038815;
      if (cVar3 != 'Z') {
        if (cVar3 != 'a') {
          if (cVar3 != 'c') goto LAB_140038820;
          goto LAB_140038780;
        }
        goto LAB_14003875a;
      }
      uVar8 = FUN_140039394((longlong)param_1);
    }
  }
  else if (cVar3 < 'p') {
    if (cVar3 == 'o') {
      if (((uint)param_1[5] >> 5 & 1) != 0) {
        *(uint *)(param_1 + 5) = (uint)param_1[5] | 0x80;
      }
      uVar8 = FUN_140036254((longlong)param_1);
    }
    else {
      if (((cVar3 == 'e') || (cVar3 == 'f')) || (cVar3 == 'g')) goto LAB_14003875a;
      if (cVar3 == 'i') goto LAB_1400387bd;
      if (cVar3 != 'n') goto LAB_140038820;
      uVar8 = FUN_140039ae4((longlong)param_1);
    }
  }
  else {
    if (cVar3 == 'p') {
      *(undefined4 *)(param_1 + 6) = 0x10;
      *(undefined4 *)((longlong)param_1 + 0x34) = 0xb;
LAB_140038815:
      bVar10 = 1;
    }
    else {
      if (cVar3 == 's') goto LAB_140038800;
      if (cVar3 == 'u') goto LAB_1400387c1;
      if (cVar3 != 'x') goto LAB_140038820;
      bVar10 = 0;
    }
    uVar8 = FUN_140036a74((longlong)param_1,bVar10);
  }
LAB_14003881c:
  if ((char)uVar8 == '\0') {
LAB_140038820:
    return uVar8 & 0xffffffffffffff00;
  }
  if ((char)param_1[7] != '\0') goto LAB_140038b04;
  uVar7 = (uint)param_1[5];
  lVar12 = 0;
  local_48 = (uint)local_48._3_1_ << 0x18;
  if ((uVar7 >> 4 & 1) != 0) {
    if ((uVar7 >> 6 & 1) == 0) {
      if ((uVar7 & 1) == 0) {
        if ((uVar7 >> 1 & 1) == 0) goto LAB_140038873;
        local_48 = CONCAT31(local_48._1_3_,0x20);
      }
      else {
        local_48 = CONCAT31(local_48._1_3_,0x2b);
      }
    }
    else {
      local_48 = CONCAT31(local_48._1_3_,0x2d);
    }
    lVar12 = 1;
  }
LAB_140038873:
  cVar3 = *(char *)((longlong)param_1 + 0x39);
  if (((cVar3 + 0xa8U & 0xdf) == 0) && ((uVar7 >> 5 & 1) != 0)) {
    bVar5 = true;
  }
  else {
    bVar5 = false;
  }
  if ((bVar5) || ((cVar3 + 0xbfU & 0xdf) == 0)) {
    local_44[lVar12 + -4] = 0x30;
    if ((cVar3 == 'X') || (cVar3 == 'A')) {
      bVar13 = 0x58;
    }
    local_44[lVar12 + -3] = bVar13;
    lVar12 = lVar12 + 2;
  }
  iVar11 = (int)lVar12;
  iVar16 = (*(int *)((longlong)param_1 + 0x2c) - iVar11) - (int)param_1[9];
  if ((uVar7 & 0xc) == 0) {
    uVar8 = param_1[1];
    iVar14 = 0;
    if (0 < iVar16) {
      while ((((*(uint *)(param_1[0x8c] + 0x14) >> 0xc & 1) != 0 &&
              (*(longlong *)(param_1[0x8c] + 8) == 0)) ||
             (uVar9 = FUN_14003434c(0x20,(FILE *)param_1[0x8c],uVar8), (int)uVar9 != -1))) {
        uVar9 = param_1[4];
        *(int *)(param_1 + 4) = (int)uVar9 + 1;
        if (((int)uVar9 == -2) || (iVar14 = iVar14 + 1, iVar16 <= iVar14)) goto LAB_14003892a;
      }
      *(undefined4 *)(param_1 + 4) = 0xffffffff;
    }
  }
LAB_14003892a:
  puVar2 = param_1 + 0x8c;
  puVar1 = param_1 + 4;
  if (((*(uint *)(*puVar2 + 0x14) >> 0xc & 1) == 0) || (*(longlong *)(*puVar2 + 8) != 0)) {
    FUN_140039fb0((longlong *)puVar2,(byte *)&local_48,iVar11,(int *)puVar1,param_1[1]);
  }
  else {
    *(uint *)puVar1 = (uint)*puVar1 + iVar11;
  }
  if ((((uint)param_1[5] >> 3 & 1) != 0) && (((uint)param_1[5] >> 2 & 1) == 0)) {
    uVar8 = param_1[1];
    iVar11 = 0;
    if (0 < iVar16) {
      while ((((*(uint *)(*puVar2 + 0x14) >> 0xc & 1) != 0 && (*(longlong *)(*puVar2 + 8) == 0)) ||
             (uVar9 = FUN_14003434c(0x30,(FILE *)*puVar2,uVar8), (int)uVar9 != -1))) {
        uVar9 = *puVar1;
        *(uint *)puVar1 = (uint)uVar9 + 1;
        if (((uint)uVar9 == 0xfffffffe) || (iVar11 = iVar11 + 1, iVar16 <= iVar11))
        goto LAB_1400389d2;
      }
      *(uint *)puVar1 = 0xffffffff;
    }
  }
LAB_1400389d2:
  if ((*(char *)((longlong)param_1 + 0x4c) == '\0') || ((int)param_1[9] < 1)) {
    if (((*(uint *)(*puVar2 + 0x14) >> 0xc & 1) == 0) ||
       (uVar8 = *puVar2, *(longlong *)(uVar8 + 8) != 0)) {
      uVar8 = FUN_140039fb0((longlong *)puVar2,(byte *)param_1[8],(int)param_1[9],(int *)puVar1,
                            param_1[1]);
    }
    else {
      *(uint *)puVar1 = (uint)*puVar1 + (int)param_1[9];
    }
  }
  else {
    pWVar15 = (WCHAR *)param_1[8];
    iVar11 = 0;
    do {
      WVar4 = *pWVar15;
      local_48 = 0;
      pWVar15 = pWVar15 + 1;
      iVar14 = FUN_140045cac(&local_48,(undefined1 (*) [32])local_44,6,WVar4,(longlong *)param_1[1])
      ;
      uVar8 = CONCAT44(extraout_var,iVar14);
      if ((iVar14 != 0) || (local_48 == 0)) {
        *(uint *)puVar1 = 0xffffffff;
        break;
      }
      if (((*(uint *)(*puVar2 + 0x14) >> 0xc & 1) == 0) ||
         (uVar8 = *puVar2, *(longlong *)(uVar8 + 8) != 0)) {
        uVar8 = FUN_140039fb0((longlong *)puVar2,local_44,local_48,(int *)puVar1,param_1[1]);
      }
      else {
        *(uint *)puVar1 = (uint)*puVar1 + local_48;
      }
      iVar11 = iVar11 + 1;
    } while (iVar11 != (int)param_1[9]);
  }
  if ((-1 < (int)(uint)*puVar1) &&
     (uVar7 = (uint)param_1[5] >> 2, uVar8 = (ulonglong)uVar7, (uVar7 & 1) != 0)) {
    uVar9 = param_1[1];
    iVar11 = 0;
    if (0 < iVar16) {
      while ((((*(uint *)(*puVar2 + 0x14) >> 0xc & 1) != 0 && (*(longlong *)(*puVar2 + 8) == 0)) ||
             (uVar8 = FUN_14003434c(0x20,(FILE *)*puVar2,uVar9), (int)uVar8 != -1))) {
        uVar6 = *puVar1;
        uVar7 = (uint)uVar6 + 1;
        uVar8 = (ulonglong)uVar7;
        *(uint *)puVar1 = uVar7;
        if (((uint)uVar6 == 0xfffffffe) || (iVar11 = iVar11 + 1, iVar16 <= iVar11))
        goto LAB_140038b04;
      }
      *(uint *)puVar1 = 0xffffffff;
    }
  }
LAB_140038b04:
  return CONCAT71((int7)(uVar8 >> 8),1);
}

