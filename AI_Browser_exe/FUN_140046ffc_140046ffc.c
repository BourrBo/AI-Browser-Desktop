// FUN_140046ffc @ 140046ffc

/* WARNING: Function: __chkstk replaced with injection: alloca_probe */
/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

ulonglong FUN_140046ffc(longlong *param_1,ushort *param_2,uint param_3,char *param_4,int param_5,
                       undefined8 param_6,int param_7,UINT param_8,int param_9)

{
  longlong lVar1;
  int iVar2;
  uint uVar3;
  int iVar4;
  size_t sVar5;
  ulonglong uVar6;
  undefined4 *puVar7;
  ulonglong uVar8;
  LPCWSTR pWVar9;
  LPCWSTR pWVar10;
  undefined1 *puVar11;
  undefined1 *puVar12;
  undefined1 *puVar13;
  undefined1 *puVar14;
  undefined1 auStackY_88 [32];
  undefined4 local_38 [2];
  ulonglong local_30;
  
  puVar11 = auStackY_88;
  puVar13 = auStackY_88;
  local_30 = DAT_140071348 ^ (ulonglong)local_38;
  iVar2 = param_5;
  if (0 < param_5) {
    sVar5 = __strncnt(param_4,(longlong)param_5);
    iVar4 = (int)sVar5;
    iVar2 = iVar4 + 1;
    if (param_5 <= iVar4) {
      iVar2 = iVar4;
    }
  }
  if (param_8 == 0) {
    param_8 = *(UINT *)(*param_1 + 0xc);
  }
  uVar6 = FUN_140046d30(param_8,(-(uint)(param_9 != 0) & 8) + 1,param_4,iVar2,(LPWSTR)0x0,0);
  pWVar9 = (LPCWSTR)0x0;
  iVar4 = (int)uVar6;
  puVar14 = auStackY_88;
  if (iVar4 == 0) goto LAB_140047307;
  uVar6 = (longlong)iVar4 * 2 + 0x10;
  uVar6 = -(ulonglong)((ulonglong)((longlong)iVar4 * 2) < uVar6) & uVar6;
  if (uVar6 == 0) {
LAB_1400472ed:
    uVar6 = 0;
    if (pWVar9 != (LPCWSTR)0x0) goto LAB_1400472f4;
  }
  else {
    if (uVar6 < 0x401) {
      uVar8 = uVar6 + 0xf;
      if (uVar8 <= uVar6) {
        uVar8 = 0xffffffffffffff0;
      }
      lVar1 = -(uVar8 & 0xfffffffffffffff0);
      puVar13 = auStackY_88 + lVar1;
      puVar11 = auStackY_88 + lVar1;
      puVar7 = (undefined4 *)((longlong)local_38 + lVar1);
      pWVar9 = (LPCWSTR)0x0;
      if (puVar7 == (undefined4 *)0x0) goto LAB_1400472ed;
      *puVar7 = 0xcccc;
LAB_140047108:
      pWVar9 = (LPCWSTR)(puVar7 + 4);
      puVar13 = puVar11;
    }
    else {
      puVar7 = _malloc_base(uVar6);
      pWVar9 = (LPCWSTR)0x0;
      puVar13 = auStackY_88;
      if (puVar7 != (undefined4 *)0x0) {
        *puVar7 = 0xdddd;
        goto LAB_140047108;
      }
    }
    if (pWVar9 == (LPCWSTR)0x0) goto LAB_1400472ed;
    *(int *)(puVar13 + 0x28) = iVar4;
    *(LPCWSTR *)(puVar13 + 0x20) = pWVar9;
    *(undefined8 *)(puVar13 + -8) = 0x140047132;
    iVar2 = FUN_140046d30(param_8,1,param_4,iVar2,*(LPWSTR *)(puVar13 + 0x20),
                          *(int *)(puVar13 + 0x28));
    if (iVar2 == 0) goto LAB_1400472ed;
    *(undefined8 *)(puVar13 + 0x40) = 0;
    *(undefined8 *)(puVar13 + 0x38) = 0;
    *(undefined8 *)(puVar13 + 0x30) = 0;
    *(undefined4 *)(puVar13 + 0x28) = 0;
    *(undefined8 *)(puVar13 + 0x20) = 0;
    *(undefined8 *)(puVar13 + -8) = 0x140047165;
    iVar2 = FUN_140041d84(param_2,param_3,pWVar9,iVar4,*(LPWSTR *)(puVar13 + 0x20),
                          *(int *)(puVar13 + 0x28),*(undefined8 *)(puVar13 + 0x30),
                          *(undefined8 *)(puVar13 + 0x38),*(undefined8 *)(puVar13 + 0x40));
    pWVar10 = (LPCWSTR)0x0;
    uVar6 = (ulonglong)iVar2;
    if (iVar2 == 0) goto LAB_1400472ed;
    if ((param_3 & 0x400) == 0) {
      uVar8 = uVar6 * 2 + 0x10;
      uVar8 = -(ulonglong)(uVar6 * 2 < uVar8) & uVar8;
      if (uVar8 == 0) goto LAB_1400472d0;
      if (uVar8 < 0x401) {
        uVar6 = uVar8 + 0xf;
        if (uVar6 <= uVar8) {
          uVar6 = 0xffffffffffffff0;
        }
        *(undefined8 *)(puVar13 + -8) = 0x140047208;
        lVar1 = -(uVar6 & 0xfffffffffffffff0);
        puVar12 = puVar13 + lVar1;
        puVar7 = (undefined4 *)(puVar13 + lVar1 + 0x50);
        puVar13 = puVar13 + lVar1;
        if (puVar7 != (undefined4 *)0x0) {
          *puVar7 = 0xcccc;
          puVar13 = puVar12;
LAB_140047236:
          pWVar10 = (LPCWSTR)(puVar7 + 4);
          goto LAB_14004723a;
        }
      }
      else {
        *(undefined8 *)(puVar13 + -8) = 0x140047226;
        puVar7 = _malloc_base(uVar8);
        pWVar10 = (LPCWSTR)0x0;
        if (puVar7 != (undefined4 *)0x0) {
          *puVar7 = 0xdddd;
          goto LAB_140047236;
        }
LAB_14004723a:
        if (pWVar10 != (LPCWSTR)0x0) {
          *(undefined8 *)(puVar13 + 0x40) = 0;
          *(undefined8 *)(puVar13 + 0x38) = 0;
          *(undefined8 *)(puVar13 + 0x30) = 0;
          *(int *)(puVar13 + 0x28) = iVar2;
          *(LPCWSTR *)(puVar13 + 0x20) = pWVar10;
          *(undefined8 *)(puVar13 + -8) = 0x14004726c;
          iVar4 = FUN_140041d84(param_2,param_3,pWVar9,iVar4,*(LPWSTR *)(puVar13 + 0x20),
                                *(int *)(puVar13 + 0x28),*(undefined8 *)(puVar13 + 0x30),
                                *(undefined8 *)(puVar13 + 0x38),*(undefined8 *)(puVar13 + 0x40));
          if (iVar4 != 0) {
            *(undefined8 *)(puVar13 + 0x38) = 0;
            *(undefined8 *)(puVar13 + 0x30) = 0;
            if (param_7 == 0) {
              *(undefined4 *)(puVar13 + 0x28) = 0;
              *(undefined8 *)(puVar13 + 0x20) = 0;
              *(undefined8 *)(puVar13 + -8) = 0x14004729a;
              uVar3 = FUN_140046dc0(param_8,0,pWVar10,iVar2,*(LPSTR *)(puVar13 + 0x20),
                                    *(int *)(puVar13 + 0x28),*(LPBOOL *)(puVar13 + 0x30),
                                    *(LPBOOL *)(puVar13 + 0x38));
              if (uVar3 == 0) goto LAB_1400472d0;
            }
            else {
              *(int *)(puVar13 + 0x28) = param_7;
              *(undefined8 *)(puVar13 + 0x20) = param_6;
              *(undefined8 *)(puVar13 + -8) = 0x1400472b4;
              uVar3 = FUN_140046dc0(param_8,0,pWVar10,iVar2,*(LPSTR *)(puVar13 + 0x20),
                                    *(int *)(puVar13 + 0x28),*(LPBOOL *)(puVar13 + 0x30),
                                    *(LPBOOL *)(puVar13 + 0x38));
              if (uVar3 == 0) goto LAB_1400472d5;
            }
            uVar6 = (ulonglong)uVar3;
            if (*(int *)(pWVar10 + -8) == 0xdddd) {
              *(undefined8 *)(puVar13 + -8) = 0x1400472cb;
              FUN_1400403b4(pWVar10 + -8);
            }
            goto LAB_1400472f4;
          }
LAB_1400472d0:
          if (pWVar10 != (LPCWSTR)0x0) {
LAB_1400472d5:
            if (*(int *)(pWVar10 + -8) == 0xdddd) {
              *(undefined8 *)(puVar13 + -8) = 0x1400472e6;
              FUN_1400403b4(pWVar10 + -8);
            }
          }
        }
      }
      uVar6 = 0;
    }
    else if (param_7 != 0) {
      if (iVar2 <= param_7) {
        *(undefined8 *)(puVar13 + 0x40) = 0;
        *(undefined8 *)(puVar13 + 0x38) = 0;
        *(undefined8 *)(puVar13 + 0x30) = 0;
        *(int *)(puVar13 + 0x28) = param_7;
        *(undefined8 *)(puVar13 + 0x20) = param_6;
        *(undefined8 *)(puVar13 + -8) = 0x1400471bd;
        uVar3 = FUN_140041d84(param_2,param_3,pWVar9,iVar4,*(LPWSTR *)(puVar13 + 0x20),
                              *(int *)(puVar13 + 0x28),*(undefined8 *)(puVar13 + 0x30),
                              *(undefined8 *)(puVar13 + 0x38),*(undefined8 *)(puVar13 + 0x40));
        uVar6 = (ulonglong)uVar3;
        if (uVar3 != 0) goto LAB_1400472f4;
      }
      goto LAB_1400472ed;
    }
LAB_1400472f4:
    if (*(int *)(pWVar9 + -8) == 0xdddd) {
      *(undefined8 *)(puVar13 + -8) = 0x140047305;
      FUN_1400403b4(pWVar9 + -8);
    }
  }
  uVar6 = uVar6 & 0xffffffff;
  puVar14 = puVar13;
LAB_140047307:
  *(undefined8 *)(puVar14 + -8) = 0x140047313;
  return uVar6;
}

