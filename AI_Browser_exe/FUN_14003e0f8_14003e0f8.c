// FUN_14003e0f8 @ 14003e0f8

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

__acrt_ptd *
FUN_14003e0f8(wchar_t *param_1,__acrt_ptd *param_2,rsize_t param_3,short *param_4,ulonglong param_5,
             undefined4 *param_6)

{
  __acrt_ptd *_Src;
  wchar_t wVar1;
  wchar_t wVar2;
  short sVar3;
  short sVar4;
  bool bVar5;
  errno_t eVar6;
  ulong uVar7;
  int iVar8;
  uint uVar9;
  __acrt_ptd *p_Var10;
  undefined8 uVar11;
  ulonglong uVar12;
  uint uVar13;
  wchar_t *pwVar14;
  longlong lVar15;
  longlong lVar16;
  __acrt_ptd *unaff_R13;
  char cVar17;
  char cVar18;
  ulonglong uVar19;
  undefined1 auStackY_2a8 [32];
  ulonglong local_278;
  __acrt_ptd *local_270;
  __acrt_ptd *local_268;
  short *local_260;
  ulonglong local_258;
  __acrt_ptd *local_250;
  char local_248;
  undefined4 *local_240;
  rsize_t local_238;
  __acrt_ptd *local_230;
  WCHAR local_228 [128];
  ushort local_128;
  ushort local_126;
  ushort local_124;
  short local_122;
  short local_120;
  short sStack_11e;
  wchar_t local_108 [88];
  ulonglong local_58;
  ulonglong uVar20;
  
  local_58 = DAT_140071348 ^ (ulonglong)auStackY_2a8;
  local_278 = param_5;
  local_240 = param_6;
  if (param_1 == (wchar_t *)0x0) {
    return unaff_R13;
  }
  local_238 = param_3;
  local_230 = param_2;
  if ((*param_1 == L'C') && (param_1[1] == L'\0')) {
    eVar6 = wcscpy_s((wchar_t *)param_2,param_3,L"C");
    if (eVar6 == 0) {
      *param_6 = 0;
      return unaff_R13;
    }
    goto LAB_14003e54b;
  }
  p_Var10 = FUN_140040054();
  local_250 = p_Var10 + 0x98;
  local_258 = param_5;
  cVar17 = '\0';
  local_248 = '\0';
  local_270 = p_Var10 + 0xb8;
  local_268 = p_Var10 + 0xbc;
  _Src = p_Var10 + 0x1c2;
  local_260 = param_4;
  uVar7 = FUN_140049c3c(param_4,param_5,(longlong)(p_Var10 + 0x2f0),0x55);
  if (uVar7 != 0) goto LAB_14003e54b;
  uVar19 = 0xffffffffffffffff;
  do {
    uVar20 = uVar19;
    uVar19 = uVar20 + 1;
  } while (param_1[uVar19] != L'\0');
  if (uVar19 < 0x83) {
    p_Var10 = _Src;
    do {
      wVar1 = *(wchar_t *)p_Var10;
      wVar2 = *(wchar_t *)(p_Var10 + ((longlong)param_1 - (longlong)_Src));
      if (wVar1 != wVar2) break;
      p_Var10 = p_Var10 + 2;
    } while (wVar2 != L'\0');
    cVar18 = '\0';
    if (wVar1 != wVar2) {
      p_Var10 = local_268;
      do {
        sVar3 = *(short *)p_Var10;
        sVar4 = *(short *)(p_Var10 + ((longlong)param_1 - (longlong)local_268));
        if (sVar3 != sVar4) break;
        p_Var10 = p_Var10 + 2;
      } while (sVar4 != 0);
      if (sVar3 != sVar4) goto LAB_14003e275;
    }
LAB_14003e51f:
    cVar17 = cVar18;
    *local_240 = *(undefined4 *)local_270;
    eVar6 = wcscpy_s((wchar_t *)local_230,local_238,(wchar_t *)_Src);
    if (eVar6 != 0) goto LAB_14003e54b;
  }
  else {
LAB_14003e275:
    bVar5 = FUN_140041ed0();
    uVar11 = FUN_14003de64((undefined1 (*) [32])local_228,param_1);
    p_Var10 = local_270;
    if ((int)uVar11 == 0) {
      if (bVar5) {
        uVar11 = FUN_14004be24(local_228,(uint *)local_270,local_228);
        iVar8 = (int)uVar11;
      }
      else {
        uVar11 = __acrt_get_qualified_locale_downlevel
                           ((longlong)local_228,(UINT *)local_270,local_228);
        iVar8 = (int)uVar11;
      }
      if (iVar8 == 0) goto LAB_14003e30e;
      FUN_14003ddc0((wchar_t *)_Src,0x83,local_228);
      lVar15 = -1;
      do {
        lVar16 = lVar15;
        lVar15 = lVar16 + 1;
      } while (local_108[lVar15] != L'\0');
      cVar18 = '\x01';
      uVar7 = FUN_140049c3c(param_4,local_278,(longlong)local_108,lVar16 + 2);
      if (uVar7 != 0) goto LAB_14003e560;
LAB_14003e4e7:
      if ((*param_1 == L'\0') || (0x82 < uVar19)) {
        *(undefined2 *)local_268 = 0;
      }
      else {
        uVar7 = FUN_140049c3c((short *)local_268,0x83,(longlong)param_1,uVar20 + 2);
        if (uVar7 != 0) {
LAB_14003e560:
                    /* WARNING: Subroutine does not return */
          _invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
        }
      }
      goto LAB_14003e51f;
    }
LAB_14003e30e:
    iVar8 = FUN_140041c9c((ushort *)param_1);
    if (iVar8 != 0) {
      local_278 = local_278 & 0xffffffff00000000;
      iVar8 = FUN_140041b30((ushort *)param_1,0x20001004,(LPWSTR)&local_278,2);
      if ((iVar8 == 0) || (uVar13 = (uint)local_278, (uint)local_278 == 0)) {
        uVar13 = 0xfde9;
      }
      *(uint *)p_Var10 = uVar13 & 0xffff;
      lVar15 = uVar20 + 2;
      uVar7 = FUN_140049c3c((short *)_Src,0x83,(longlong)param_1,lVar15);
      pwVar14 = param_1;
      if (uVar7 != 0) goto LAB_14003e560;
LAB_14003e4d8:
      FUN_14003dc88(&local_260,(longlong)pwVar14,lVar15);
      cVar18 = local_248;
      goto LAB_14003e4e7;
    }
    uVar12 = FUN_14003ee4c((undefined1 (*) [32])local_228,param_1);
    if (((char)uVar12 != '\0') && (iVar8 = FUN_140041c9c((ushort *)local_108), iVar8 != 0)) {
      if (local_128 == 0) {
        local_278 = local_278 & 0xffffffff00000000;
        iVar8 = FUN_140041b30((ushort *)local_108,0x20001004,(LPWSTR)&local_278,2);
        if ((iVar8 == 0) || (uVar13 = (uint)local_278, (uint)local_278 == 0)) goto LAB_14003e48e;
      }
      else {
        uVar9 = (uint)local_128;
        uVar13 = uVar9 + 0x20;
        if (0x19 < uVar9 - 0x41) {
          uVar13 = uVar9;
        }
        if (uVar13 == 0x75) {
          uVar13 = local_126 + 0x20;
          if (0x19 < local_126 - 0x41) {
            uVar13 = (uint)local_126;
          }
          if (uVar13 == 0x74) {
            uVar13 = local_124 + 0x20;
            if (0x19 < local_124 - 0x41) {
              uVar13 = (uint)local_124;
            }
            if (((uVar13 == 0x66) && (local_122 == 0x38)) && (local_120 == 0)) goto LAB_14003e48e;
          }
        }
        if (((local_122 != 0x2d) || (local_120 != 0x38)) || (sStack_11e != 0)) goto LAB_14003e42c;
LAB_14003e48e:
        uVar13 = 0xfde9;
      }
      *(uint *)p_Var10 = uVar13 & 0xffff;
      uVar7 = FUN_140049c3c((short *)_Src,0x83,(longlong)param_1,uVar20 + 2);
      lVar16 = -1;
      if (uVar7 != 0) goto LAB_14003e560;
      do {
        lVar15 = lVar16;
        lVar16 = lVar15 + 1;
      } while (local_108[lVar16] != L'\0');
      lVar15 = lVar15 + 2;
      pwVar14 = local_108;
      goto LAB_14003e4d8;
    }
  }
LAB_14003e42c:
  if ((cVar17 != '\0') ||
     (uVar7 = FUN_140049c3c((short *)(local_250 + 600),0x55,(longlong)local_260,local_258),
     uVar7 == 0)) {
    return unaff_R13;
  }
LAB_14003e54b:
                    /* WARNING: Subroutine does not return */
  _invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
}

