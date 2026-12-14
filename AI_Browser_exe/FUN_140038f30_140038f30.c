// FUN_140038f30 @ 140038f30

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

ulonglong FUN_140038f30(ulonglong *param_1)

{
  ulonglong *puVar1;
  string_output_adapter<wchar_t> *this;
  short sVar2;
  ulonglong uVar3;
  longlong lVar4;
  longlong *plVar5;
  bool bVar6;
  ushort uVar7;
  longlong *plVar8;
  undefined4 extraout_var;
  longlong *extraout_RAX;
  byte bVar9;
  ulonglong uVar10;
  int iVar11;
  undefined2 uVar12;
  int iVar13;
  ulonglong uVar14;
  uint uVar15;
  byte *pbVar17;
  undefined1 auStackY_78 [32];
  WCHAR local_48 [2];
  undefined4 local_44;
  undefined2 local_40;
  longlong *local_38;
  ulonglong uVar16;
  
  plVar8 = (longlong *)(DAT_140071348 ^ (ulonglong)auStackY_78);
  uVar12 = 0x78;
  uVar7 = *(ushort *)((longlong)param_1 + 0x3a);
  local_38 = plVar8;
  if (uVar7 < 0x65) {
    if (uVar7 == 100) {
LAB_14003900d:
      *(uint *)(param_1 + 5) = (uint)param_1[5] | 0x10;
LAB_140039011:
      plVar8 = (longlong *)FUN_140036868((longlong)param_1,0);
    }
    else if (uVar7 < 0x54) {
      if (uVar7 == 0x53) {
LAB_140039053:
        plVar8 = (longlong *)FUN_140039c38(param_1);
      }
      else {
        if (uVar7 != 0x41) {
          if (uVar7 == 0x43) {
LAB_140038fc7:
            plVar8 = (longlong *)FUN_140039a20(param_1);
            goto LAB_140039075;
          }
          if (((uVar7 != 0x45) && (uVar7 != 0x46)) && (uVar7 != 0x47)) goto LAB_14003907c;
        }
LAB_140038f9f:
        plVar8 = (longlong *)FUN_1400396e4(param_1);
      }
    }
    else {
      if (uVar7 == 0x58) goto LAB_14003906b;
      if (uVar7 != 0x5a) {
        if (uVar7 != 0x61) {
          if (uVar7 != 99) goto LAB_14003907c;
          goto LAB_140038fc7;
        }
        goto LAB_140038f9f;
      }
      plVar8 = (longlong *)FUN_140039410(param_1);
    }
  }
  else if (uVar7 < 0x70) {
    if (uVar7 == 0x6f) {
      if (((uint)param_1[5] >> 5 & 1) != 0) {
        *(uint *)(param_1 + 5) = (uint)param_1[5] | 0x80;
      }
      plVar8 = (longlong *)FUN_140036458((longlong)param_1);
    }
    else {
      if (((uVar7 == 0x65) || (uVar7 == 0x66)) || (uVar7 == 0x67)) goto LAB_140038f9f;
      if (uVar7 == 0x69) goto LAB_14003900d;
      if (uVar7 != 0x6e) goto LAB_14003907c;
      plVar8 = (longlong *)FUN_140039ae4((longlong)param_1);
    }
  }
  else {
    if (uVar7 == 0x70) {
      *(undefined4 *)(param_1 + 6) = 0x10;
      *(undefined4 *)((longlong)param_1 + 0x34) = 0xb;
LAB_14003906b:
      bVar9 = 1;
    }
    else {
      if (uVar7 == 0x73) goto LAB_140039053;
      if (uVar7 == 0x75) goto LAB_140039011;
      if (uVar7 != 0x78) goto LAB_14003907c;
      bVar9 = 0;
    }
    plVar8 = (longlong *)FUN_140036c78((longlong)param_1,bVar9);
  }
LAB_140039075:
  uVar14 = 0;
  if ((char)plVar8 == '\0') {
LAB_14003907c:
    return (ulonglong)plVar8 & 0xffffffffffffff00;
  }
  if ((char)param_1[7] != '\0') goto LAB_140039367;
  uVar15 = (uint)param_1[5];
  local_44 = 0;
  local_40 = 0;
  uVar10 = uVar14;
  if ((uVar15 >> 4 & 1) != 0) {
    if ((uVar15 >> 6 & 1) == 0) {
      if ((uVar15 & 1) != 0) {
        uVar7 = 0x2b;
        goto LAB_1400390bb;
      }
      if ((uVar15 >> 1 & 1) == 0) goto LAB_1400390e1;
      local_44 = 0x20;
    }
    else {
      uVar7 = 0x2d;
LAB_1400390bb:
      local_44 = (uint)uVar7;
    }
    uVar10 = 1;
  }
LAB_1400390e1:
  sVar2 = *(short *)((longlong)param_1 + 0x3a);
  if (((sVar2 - 0x58U & 0xffdf) != 0) || (bVar6 = true, (uVar15 >> 5 & 1) == 0)) {
    bVar6 = false;
  }
  if ((bVar6) || ((sVar2 - 0x41U & 0xffdf) == 0)) {
    *(undefined2 *)((longlong)&local_44 + uVar10 * 2) = 0x30;
    if ((sVar2 == 0x58) || (sVar2 == 0x41)) {
      uVar12 = 0x58;
    }
    *(undefined2 *)((longlong)&local_44 + uVar10 * 2 + 2) = uVar12;
    uVar10 = uVar10 + 2;
  }
  iVar11 = (*(int *)((longlong)param_1 + 0x2c) - (int)uVar10) - (int)param_1[9];
  if (((uVar15 & 0xc) == 0) && (0 < iVar11)) {
    iVar13 = (int)param_1[4];
    uVar16 = uVar14;
    do {
      uVar3 = param_1[0x8c];
      if (*(longlong *)(uVar3 + 0x10) == *(longlong *)(uVar3 + 8)) {
        if (*(char *)(uVar3 + 0x18) == '\0') {
          iVar13 = -1;
        }
        else {
          iVar13 = iVar13 + 1;
        }
        *(int *)(param_1 + 4) = iVar13;
      }
      else {
        *(int *)(param_1 + 4) = iVar13 + 1;
        *(longlong *)(uVar3 + 0x10) = *(longlong *)(uVar3 + 0x10) + 1;
        **(undefined2 **)param_1[0x8c] = 0x20;
        *(longlong *)param_1[0x8c] = *(longlong *)param_1[0x8c] + 2;
      }
      iVar13 = (int)param_1[4];
    } while ((iVar13 != -1) &&
            (uVar15 = (int)uVar16 + 1, uVar16 = (ulonglong)uVar15, (int)uVar15 < iVar11));
  }
  puVar1 = param_1 + 4;
  this = (string_output_adapter<wchar_t> *)(param_1 + 0x8c);
  __crt_stdio_output::string_output_adapter<wchar_t>::write_string
            (this,(wchar_t *)&local_44,(int)uVar10,(int *)puVar1,
             (__crt_deferred_errno_cache *)param_1[1]);
  uVar15 = (uint)param_1[5] >> 3;
  plVar8 = (longlong *)(ulonglong)uVar15;
  if (((uVar15 & 1) != 0) && ((((uint)param_1[5] >> 2 & 1) == 0 && (0 < iVar11)))) {
    iVar13 = (int)*puVar1;
    uVar10 = uVar14;
    do {
      lVar4 = *(longlong *)this;
      plVar8 = *(longlong **)(lVar4 + 8);
      if (*(longlong **)(lVar4 + 0x10) == plVar8) {
        if (*(char *)(lVar4 + 0x18) == '\0') {
          iVar13 = -1;
        }
        else {
          iVar13 = iVar13 + 1;
        }
        *(int *)puVar1 = iVar13;
      }
      else {
        *(int *)puVar1 = iVar13 + 1;
        *(longlong *)(lVar4 + 0x10) = *(longlong *)(lVar4 + 0x10) + 1;
        *(undefined2 *)**(undefined8 **)this = 0x30;
        plVar8 = *(longlong **)this;
        *plVar8 = *plVar8 + 2;
      }
      iVar13 = (int)*puVar1;
    } while ((iVar13 != -1) &&
            (uVar15 = (int)uVar10 + 1, uVar10 = (ulonglong)uVar15, (int)uVar15 < iVar11));
  }
  if ((*(char *)((longlong)param_1 + 0x4c) == '\0') && (0 < (int)param_1[9])) {
    plVar5 = (longlong *)param_1[1];
    if ((char)plVar5[5] == '\0') {
      plVar8 = (longlong *)FUN_140039d50(plVar5);
    }
    pbVar17 = (byte *)param_1[8];
    uVar10 = uVar14;
    if ((int)param_1[9] != 0) {
      do {
        local_48[0] = L'\0';
        iVar13 = FUN_140045e5c(local_48,pbVar17,(longlong)*(int *)(plVar5[3] + 8),
                               (longlong *)param_1[1]);
        plVar8 = (longlong *)CONCAT44(extraout_var,iVar13);
        if (iVar13 < 1) {
          *(int *)puVar1 = -1;
          break;
        }
        lVar4 = *(longlong *)this;
        plVar8 = *(longlong **)(lVar4 + 8);
        if (*(longlong **)(lVar4 + 0x10) == plVar8) {
          if (*(char *)(lVar4 + 0x18) == '\0') {
            *(int *)puVar1 = -1;
          }
          else {
            *(int *)puVar1 = (int)*puVar1 + 1;
          }
        }
        else {
          *(int *)puVar1 = (int)*puVar1 + 1;
          *(longlong *)(lVar4 + 0x10) = *(longlong *)(lVar4 + 0x10) + 1;
          *(WCHAR *)**(undefined8 **)this = local_48[0];
          plVar8 = *(longlong **)this;
          *plVar8 = *plVar8 + 2;
        }
        pbVar17 = pbVar17 + iVar13;
        uVar15 = (int)uVar10 + 1;
        uVar10 = (ulonglong)uVar15;
      } while (uVar15 != (uint)param_1[9]);
    }
  }
  else {
    __crt_stdio_output::string_output_adapter<wchar_t>::write_string
              (this,(wchar_t *)param_1[8],(int)param_1[9],(int *)puVar1,
               (__crt_deferred_errno_cache *)param_1[1]);
    plVar8 = extraout_RAX;
  }
  iVar13 = (int)*puVar1;
  if (((-1 < iVar13) &&
      (uVar15 = (uint)param_1[5] >> 2, plVar8 = (longlong *)(ulonglong)uVar15, (uVar15 & 1) != 0))
     && (0 < iVar11)) {
    do {
      lVar4 = *(longlong *)this;
      plVar8 = *(longlong **)(lVar4 + 8);
      if (*(longlong **)(lVar4 + 0x10) == plVar8) {
        if (*(char *)(lVar4 + 0x18) == '\0') {
          iVar13 = -1;
        }
        else {
          iVar13 = iVar13 + 1;
        }
        *(int *)puVar1 = iVar13;
      }
      else {
        *(int *)puVar1 = iVar13 + 1;
        *(longlong *)(lVar4 + 0x10) = *(longlong *)(lVar4 + 0x10) + 1;
        *(undefined2 *)**(undefined8 **)this = 0x20;
        plVar8 = *(longlong **)this;
        *plVar8 = *plVar8 + 2;
      }
      iVar13 = (int)*puVar1;
    } while ((iVar13 != -1) &&
            (uVar15 = (int)uVar14 + 1, uVar14 = (ulonglong)uVar15, (int)uVar15 < iVar11));
  }
LAB_140039367:
  return CONCAT71((int7)((ulonglong)plVar8 >> 8),1);
}

