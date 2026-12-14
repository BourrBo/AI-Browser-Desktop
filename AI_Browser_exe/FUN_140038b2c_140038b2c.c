// FUN_140038b2c @ 140038b2c

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

ulonglong FUN_140038b2c(ulonglong *param_1)

{
  ulonglong *puVar1;
  string_output_adapter<char> *this;
  char cVar2;
  WCHAR WVar3;
  ulonglong uVar4;
  bool bVar5;
  uint uVar6;
  longlong *plVar7;
  undefined4 extraout_var;
  longlong *extraout_RAX;
  longlong *extraout_RAX_00;
  byte bVar8;
  longlong lVar9;
  int iVar10;
  char cVar11;
  int iVar12;
  int iVar13;
  WCHAR *pWVar14;
  longlong lVar15;
  undefined1 auStackY_78 [32];
  undefined4 local_48;
  char local_44 [12];
  longlong *local_38;
  
  plVar7 = (longlong *)(DAT_140071348 ^ (ulonglong)auStackY_78);
  cVar11 = 'x';
  cVar2 = *(char *)((longlong)param_1 + 0x39);
  lVar15 = 1;
  local_38 = plVar7;
  if (cVar2 < 'e') {
    if (cVar2 == 'd') {
LAB_140038c0b:
      *(uint *)(param_1 + 5) = (uint)param_1[5] | 0x10;
LAB_140038c0f:
      plVar7 = (longlong *)FUN_140036664((longlong)param_1,0);
    }
    else if (cVar2 < 'T') {
      if (cVar2 == 'S') {
LAB_140038c52:
        plVar7 = (longlong *)FUN_140039b9c((longlong)param_1);
      }
      else {
        if (cVar2 != 'A') {
          if (cVar2 == 'C') {
LAB_140038bc5:
            plVar7 = (longlong *)FUN_14003994c((longlong)param_1);
            goto LAB_140038c75;
          }
          if (((cVar2 != 'E') && (cVar2 != 'F')) && (cVar2 != 'G')) goto LAB_140038c79;
        }
LAB_140038b9c:
        plVar7 = (longlong *)FUN_140039490(param_1);
      }
    }
    else {
      if (cVar2 == 'X') goto LAB_140038c6a;
      if (cVar2 != 'Z') {
        if (cVar2 != 'a') {
          if (cVar2 != 'c') goto LAB_140038c79;
          goto LAB_140038bc5;
        }
        goto LAB_140038b9c;
      }
      plVar7 = (longlong *)FUN_140039394((longlong)param_1);
    }
  }
  else if (cVar2 < 'p') {
    if (cVar2 == 'o') {
      if (((uint)param_1[5] >> 5 & 1) != 0) {
        *(uint *)(param_1 + 5) = (uint)param_1[5] | 0x80;
      }
      plVar7 = (longlong *)FUN_140036254((longlong)param_1);
    }
    else {
      if (((cVar2 == 'e') || (cVar2 == 'f')) || (cVar2 == 'g')) goto LAB_140038b9c;
      if (cVar2 == 'i') goto LAB_140038c0b;
      if (cVar2 != 'n') goto LAB_140038c79;
      plVar7 = (longlong *)FUN_140039ae4((longlong)param_1);
    }
  }
  else {
    if (cVar2 == 'p') {
      *(undefined4 *)(param_1 + 6) = 0x10;
      *(undefined4 *)((longlong)param_1 + 0x34) = 0xb;
LAB_140038c6a:
      bVar8 = 1;
    }
    else {
      if (cVar2 == 's') goto LAB_140038c52;
      if (cVar2 == 'u') goto LAB_140038c0f;
      if (cVar2 != 'x') goto LAB_140038c79;
      bVar8 = 0;
    }
    plVar7 = (longlong *)FUN_140036a74((longlong)param_1,bVar8);
  }
LAB_140038c75:
  if ((char)plVar7 != '\0') {
    if ((char)param_1[7] == '\0') {
      uVar6 = (uint)param_1[5];
      local_48 = (uint)local_48._3_1_ << 0x18;
      lVar9 = 0;
      if ((uVar6 >> 4 & 1) != 0) {
        if ((uVar6 >> 6 & 1) == 0) {
          if ((uVar6 & 1) == 0) {
            if ((uVar6 >> 1 & 1) != 0) {
              local_48 = CONCAT31(local_48._1_3_,0x20);
              lVar9 = lVar15;
            }
          }
          else {
            local_48 = CONCAT31(local_48._1_3_,0x2b);
            lVar9 = lVar15;
          }
        }
        else {
          local_48 = CONCAT31(local_48._1_3_,0x2d);
          lVar9 = lVar15;
        }
      }
      cVar2 = *(char *)((longlong)param_1 + 0x39);
      if (((cVar2 + 0xa8U & 0xdf) == 0) && ((uVar6 >> 5 & 1) != 0)) {
        bVar5 = true;
      }
      else {
        bVar5 = false;
      }
      if ((bVar5) || ((cVar2 + 0xbfU & 0xdf) == 0)) {
        local_44[lVar9 + -4] = '0';
        if ((cVar2 == 'X') || (cVar2 == 'A')) {
          cVar11 = 'X';
        }
        local_44[lVar9 + -3] = cVar11;
        lVar9 = lVar9 + 2;
      }
      iVar10 = (*(int *)((longlong)param_1 + 0x2c) - (int)lVar9) - (int)param_1[9];
      if (((uVar6 & 0xc) == 0) && (iVar13 = 0, 0 < iVar10)) {
        iVar12 = (int)param_1[4];
        do {
          uVar4 = param_1[0x8c];
          if (*(longlong *)(uVar4 + 0x10) == *(longlong *)(uVar4 + 8)) {
            if (*(char *)(uVar4 + 0x18) == '\0') {
              iVar12 = -1;
            }
            else {
              iVar12 = iVar12 + 1;
            }
            *(int *)(param_1 + 4) = iVar12;
          }
          else {
            *(int *)(param_1 + 4) = iVar12 + 1;
            *(longlong *)(uVar4 + 0x10) = *(longlong *)(uVar4 + 0x10) + 1;
            **(undefined1 **)param_1[0x8c] = 0x20;
            *(longlong *)param_1[0x8c] = *(longlong *)param_1[0x8c] + 1;
          }
          iVar12 = (int)param_1[4];
        } while ((iVar12 != -1) && (iVar13 = iVar13 + 1, iVar13 < iVar10));
      }
      puVar1 = param_1 + 4;
      this = (string_output_adapter<char> *)(param_1 + 0x8c);
      __crt_stdio_output::string_output_adapter<char>::write_string
                (this,(char *)&local_48,(int)lVar9,(int *)puVar1,
                 (__crt_deferred_errno_cache *)param_1[1]);
      if ((((uint)param_1[5] >> 3 & 1) != 0) &&
         ((((uint)param_1[5] >> 2 & 1) == 0 && (iVar13 = 0, 0 < iVar10)))) {
        iVar12 = (int)*puVar1;
        do {
          lVar15 = *(longlong *)this;
          if (*(longlong *)(lVar15 + 0x10) == *(longlong *)(lVar15 + 8)) {
            if (*(char *)(lVar15 + 0x18) == '\0') {
              iVar12 = -1;
            }
            else {
              iVar12 = iVar12 + 1;
            }
            *(int *)puVar1 = iVar12;
          }
          else {
            *(int *)puVar1 = iVar12 + 1;
            *(longlong *)(lVar15 + 0x10) = *(longlong *)(lVar15 + 0x10) + 1;
            *(undefined1 *)**(undefined8 **)this = 0x30;
            **(longlong **)this = **(longlong **)this + 1;
          }
          iVar12 = (int)*puVar1;
        } while ((iVar12 != -1) && (iVar13 = iVar13 + 1, iVar13 < iVar10));
      }
      if ((*(char *)((longlong)param_1 + 0x4c) == '\0') || ((int)param_1[9] < 1)) {
        __crt_stdio_output::string_output_adapter<char>::write_string
                  (this,(char *)param_1[8],(int)param_1[9],(int *)puVar1,
                   (__crt_deferred_errno_cache *)param_1[1]);
        plVar7 = extraout_RAX_00;
      }
      else {
        pWVar14 = (WCHAR *)param_1[8];
        iVar13 = 0;
        do {
          WVar3 = *pWVar14;
          local_48 = 0;
          pWVar14 = pWVar14 + 1;
          iVar12 = FUN_140045cac(&local_48,(undefined1 (*) [32])local_44,6,WVar3,
                                 (longlong *)param_1[1]);
          plVar7 = (longlong *)CONCAT44(extraout_var,iVar12);
          if ((iVar12 != 0) || (local_48 == 0)) {
            *(int *)puVar1 = -1;
            break;
          }
          __crt_stdio_output::string_output_adapter<char>::write_string
                    (this,local_44,local_48,(int *)puVar1,(__crt_deferred_errno_cache *)param_1[1]);
          iVar13 = iVar13 + 1;
          plVar7 = extraout_RAX;
        } while (iVar13 != (int)param_1[9]);
      }
      iVar13 = (int)*puVar1;
      if (((-1 < iVar13) &&
          (uVar6 = (uint)param_1[5] >> 2, plVar7 = (longlong *)(ulonglong)uVar6, (uVar6 & 1) != 0))
         && (iVar12 = 0, 0 < iVar10)) {
        do {
          lVar15 = *(longlong *)this;
          plVar7 = *(longlong **)(lVar15 + 8);
          if (*(longlong **)(lVar15 + 0x10) == plVar7) {
            if (*(char *)(lVar15 + 0x18) == '\0') {
              iVar13 = -1;
            }
            else {
              iVar13 = iVar13 + 1;
            }
            *(int *)puVar1 = iVar13;
          }
          else {
            *(int *)puVar1 = iVar13 + 1;
            *(longlong *)(lVar15 + 0x10) = *(longlong *)(lVar15 + 0x10) + 1;
            *(undefined1 *)**(undefined8 **)this = 0x20;
            plVar7 = *(longlong **)this;
            *plVar7 = *plVar7 + 1;
          }
          iVar13 = (int)*puVar1;
        } while ((iVar13 != -1) && (iVar12 = iVar12 + 1, iVar12 < iVar10));
      }
    }
    return CONCAT71((int7)((ulonglong)plVar7 >> 8),1);
  }
LAB_140038c79:
  return (ulonglong)plVar7 & 0xffffffffffffff00;
}

