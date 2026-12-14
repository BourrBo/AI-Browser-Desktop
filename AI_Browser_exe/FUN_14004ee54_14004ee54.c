// FUN_14004ee54 @ 14004ee54

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Function: __chkstk replaced with injection: alloca_probe */

undefined4
FUN_14004ee54(longlong *param_1,ushort *param_2,DWORD param_3,byte *param_4,int param_5,
             byte *param_6,int param_7,UINT param_8)

{
  int *piVar1;
  longlong lVar2;
  DWORD DVar3;
  byte *pbVar4;
  ushort *puVar5;
  undefined1 *puVar6;
  BOOL BVar7;
  int iVar8;
  int iVar9;
  int iVar10;
  undefined4 uVar11;
  size_t sVar12;
  BYTE *pBVar13;
  ulonglong uVar14;
  undefined4 *puVar15;
  ulonglong uVar16;
  PCNZWCH pWVar17;
  undefined1 *puVar18;
  undefined1 *puVar19;
  undefined1 *puVar20;
  undefined4 *puVar21;
  undefined1 auStackY_d8 [32];
  DWORD local_88 [2];
  byte *local_80;
  ushort *local_78;
  _cpinfo local_70;
  ulonglong local_58;
  
  puVar18 = auStackY_d8;
  puVar19 = auStackY_d8;
  puVar20 = auStackY_d8;
  local_58 = DAT_140071348 ^ (ulonglong)local_88;
  local_80 = param_6;
  local_88[0] = param_3;
  local_78 = param_2;
  if (param_5 < 1) {
    puVar6 = auStackY_d8;
    if (-2 < param_5) goto LAB_14004eebb;
    goto LAB_14004f1b1;
  }
  sVar12 = __strncnt((char *)param_4,(longlong)param_5);
  param_5 = (int)sVar12;
LAB_14004eebb:
  if (param_7 < 1) {
    puVar6 = auStackY_d8;
    if (param_7 < -1) goto LAB_14004f1b1;
  }
  else {
    sVar12 = __strncnt((char *)param_6,(longlong)param_7);
    param_7 = (int)sVar12;
  }
  if (param_8 == 0) {
    param_8 = *(UINT *)(*param_1 + 0xc);
  }
  if ((param_5 == 0) || (param_7 == 0)) {
    if (param_5 == param_7) {
LAB_14004f1d0:
      uVar11 = 2;
      puVar20 = auStackY_d8;
      goto LAB_14004f1b3;
    }
    if (param_7 < 2) {
      if (param_5 < 2) {
        BVar7 = GetCPInfo(param_8,&local_70);
        puVar6 = auStackY_d8;
        if (BVar7 == 0) goto LAB_14004f1b1;
        if (param_5 < 1) {
          if (param_7 < 1) goto LAB_14004efa4;
          if (1 < local_70.MaxCharSize) {
            pBVar13 = local_70.LeadByte;
            while ((local_70.LeadByte[0] != 0 && (pBVar13[1] != 0))) {
              if ((*pBVar13 <= *param_6) && (*param_6 <= pBVar13[1])) goto LAB_14004f1d0;
              pBVar13 = pBVar13 + 2;
              local_70.LeadByte[0] = *pBVar13;
            }
          }
          goto LAB_14004ef9a;
        }
        if (1 < local_70.MaxCharSize) {
          pBVar13 = local_70.LeadByte;
          while ((local_70.LeadByte[0] != 0 && (pBVar13[1] != 0))) {
            if ((*pBVar13 <= *param_4) && (*param_4 <= pBVar13[1])) goto LAB_14004f1d0;
            pBVar13 = pBVar13 + 2;
            local_70.LeadByte[0] = *pBVar13;
          }
        }
      }
      uVar11 = 3;
      puVar20 = auStackY_d8;
    }
    else {
LAB_14004ef9a:
      uVar11 = 1;
    }
    goto LAB_14004f1b3;
  }
LAB_14004efa4:
  iVar8 = FUN_140046d30(param_8,9,(LPCSTR)param_4,param_5,(LPWSTR)0x0,0);
  puVar6 = auStackY_d8;
  if ((iVar8 != 0) &&
     (uVar16 = (longlong)iVar8 * 2 + 0x10,
     uVar16 = -(ulonglong)((ulonglong)((longlong)iVar8 * 2) < uVar16) & uVar16, puVar6 = auStackY_d8
     , uVar16 != 0)) {
    if (uVar16 < 0x401) {
      uVar14 = uVar16 + 0xf;
      if (uVar14 <= uVar16) {
        uVar14 = 0xffffffffffffff0;
      }
      lVar2 = -(uVar14 & 0xfffffffffffffff0);
      puVar18 = auStackY_d8 + lVar2;
      puVar15 = (undefined4 *)((longlong)local_88 + lVar2);
      puVar6 = auStackY_d8 + lVar2;
      if (puVar15 == (undefined4 *)0x0) goto LAB_14004f1b1;
      *puVar15 = 0xcccc;
LAB_14004f03c:
      pWVar17 = (PCNZWCH)(puVar15 + 4);
      puVar19 = puVar18;
    }
    else {
      puVar15 = _malloc_base(uVar16);
      pWVar17 = (PCNZWCH)0x0;
      if (puVar15 != (undefined4 *)0x0) {
        *puVar15 = 0xdddd;
        goto LAB_14004f03c;
      }
    }
    puVar6 = puVar19;
    if (pWVar17 != (PCNZWCH)0x0) {
      *(int *)(puVar19 + 0x28) = iVar8;
      *(PCNZWCH *)(puVar19 + 0x20) = pWVar17;
      *(undefined8 *)(puVar19 + -8) = 0x14004f066;
      iVar9 = FUN_140046d30(param_8,1,(LPCSTR)param_4,param_5,*(LPWSTR *)(puVar19 + 0x20),
                            *(int *)(puVar19 + 0x28));
      puVar20 = puVar19;
      if (iVar9 == 0) {
LAB_14004f1a0:
        iVar8 = *(int *)(pWVar17 + -8);
      }
      else {
        *(undefined4 *)(puVar19 + 0x28) = 0;
        *(undefined8 *)(puVar19 + 0x20) = 0;
        *(undefined8 *)(puVar19 + -8) = 0x14004f08c;
        iVar9 = FUN_140046d30(param_8,9,(LPCSTR)param_6,param_7,*(LPWSTR *)(puVar19 + 0x20),
                              *(int *)(puVar19 + 0x28));
        if ((iVar9 == 0) ||
           (uVar16 = (longlong)iVar9 * 2 + 0x10,
           uVar16 = -(ulonglong)((ulonglong)((longlong)iVar9 * 2) < uVar16) & uVar16, uVar16 == 0))
        goto LAB_14004f1a0;
        if (uVar16 < 0x401) {
          uVar14 = uVar16 + 0xf;
          if (uVar14 <= uVar16) {
            uVar14 = 0xffffffffffffff0;
          }
          *(undefined8 *)(puVar19 + -8) = 0x14004f0d5;
          lVar2 = -(uVar14 & 0xfffffffffffffff0);
          puVar20 = puVar19 + lVar2;
          puVar15 = (undefined4 *)(puVar19 + lVar2 + 0x50);
          if (puVar15 == (undefined4 *)0x0) goto LAB_14004f1a0;
          *puVar15 = 0xcccc;
          puVar19 = puVar19 + lVar2;
LAB_14004f101:
          puVar21 = puVar15 + 4;
          puVar20 = puVar19;
        }
        else {
          *(undefined8 *)(puVar19 + -8) = 0x14004f0f3;
          puVar15 = _malloc_base(uVar16);
          puVar21 = (undefined4 *)0x0;
          if (puVar15 != (undefined4 *)0x0) {
            *puVar15 = 0xdddd;
            goto LAB_14004f101;
          }
        }
        pbVar4 = local_80;
        if (puVar21 == (undefined4 *)0x0) goto LAB_14004f1a0;
        piVar1 = puVar21 + -4;
        *(int *)(puVar20 + 0x28) = iVar9;
        *(undefined4 **)(puVar20 + 0x20) = puVar21;
        *(undefined8 *)(puVar20 + -8) = 0x14004f130;
        iVar10 = FUN_140046d30(param_8,1,(LPCSTR)pbVar4,param_7,*(LPWSTR *)(puVar20 + 0x20),
                               *(int *)(puVar20 + 0x28));
        DVar3 = local_88[0];
        if (iVar10 != 0) {
          *(undefined8 *)(puVar20 + 0x40) = 0;
          *(undefined8 *)(puVar20 + 0x38) = 0;
          *(undefined8 *)(puVar20 + 0x30) = 0;
          puVar5 = local_78;
          *(int *)(puVar20 + 0x28) = iVar9;
          *(undefined4 **)(puVar20 + 0x20) = puVar21;
          *(undefined8 *)(puVar20 + -8) = 0x14004f17b;
          uVar11 = FUN_140041984(puVar5,DVar3,pWVar17,iVar8,*(PCNZWCH *)(puVar20 + 0x20),
                                 *(int *)(puVar20 + 0x28),*(undefined8 *)(puVar20 + 0x30),
                                 *(undefined8 *)(puVar20 + 0x38),*(undefined8 *)(puVar20 + 0x40));
          if (*piVar1 == 0xdddd) {
            *(undefined8 *)(puVar20 + -8) = 0x14004f18f;
            FUN_1400403b4(piVar1);
          }
          if (*(int *)(pWVar17 + -8) == 0xdddd) {
            *(undefined8 *)(puVar20 + -8) = 0x14004f19c;
            FUN_1400403b4(pWVar17 + -8);
          }
          goto LAB_14004f1b3;
        }
        if (*piVar1 == 0xdddd) {
          *(undefined8 *)(puVar20 + -8) = 0x14004f148;
          FUN_1400403b4(piVar1);
        }
        iVar8 = *(int *)(pWVar17 + -8);
      }
      puVar6 = puVar20;
      if (iVar8 == 0xdddd) {
        *(undefined8 *)(puVar20 + -8) = 0x14004f1b1;
        FUN_1400403b4(pWVar17 + -8);
      }
    }
  }
LAB_14004f1b1:
  puVar20 = puVar6;
  uVar11 = 0;
LAB_14004f1b3:
  *(undefined8 *)(puVar20 + -8) = 0x14004f1bf;
  return uVar11;
}

