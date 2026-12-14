// Getcat @ 14000b02c

/* Library Function - Multiple Matches With Same Base Name
    public: static unsigned __int64 __cdecl std::num_get<char,class
   std::istreambuf_iterator<char,struct std::char_traits<char> > >::_Getcat(class std::locale::facet
   const * __ptr64 * __ptr64,class std::locale const * __ptr64)
    public: static unsigned __int64 __cdecl std::num_get<unsigned short,class
   std::istreambuf_iterator<unsigned short,struct std::char_traits<unsigned short> >
   >::_Getcat(class std::locale::facet const * __ptr64 * __ptr64,class std::locale const * __ptr64)
    public: static unsigned __int64 __cdecl std::num_get<wchar_t,class
   std::istreambuf_iterator<wchar_t,struct std::char_traits<wchar_t> > >::_Getcat(class
   std::locale::facet const * __ptr64 * __ptr64,class std::locale const * __ptr64)
    public: static unsigned __int64 __cdecl std::num_put<char,class
   std::ostreambuf_iterator<char,struct std::char_traits<char> > >::_Getcat(class std::locale::facet
   const * __ptr64 * __ptr64,class std::locale const * __ptr64)
     6 names - too many to list
   
   Library: Visual Studio 2019 Release */

undefined8 Getcat(longlong *param_1,longlong param_2)

{
  longlong lVar1;
  undefined8 *puVar2;
  char *pcVar3;
  bool bVar4;
  _Locinfo local_78 [112];
  
  bVar4 = false;
  if ((param_1 != (longlong *)0x0) && (*param_1 == 0)) {
    puVar2 = (undefined8 *)FUN_140026798(0x10);
    if (puVar2 == (undefined8 *)0x0) {
      puVar2 = (undefined8 *)0x0;
    }
    else {
      lVar1 = *(longlong *)(param_2 + 8);
      if (lVar1 == 0) {
        pcVar3 = "";
      }
      else {
        pcVar3 = *(char **)(lVar1 + 0x28);
        if (pcVar3 == (char *)0x0) {
          pcVar3 = (char *)(lVar1 + 0x30);
        }
      }
      std::_Locinfo::_Locinfo(local_78,pcVar3);
      bVar4 = true;
      *(undefined4 *)(puVar2 + 1) = 0;
      *puVar2 = std::
                num_put<unsigned_short,std::ostreambuf_iterator<unsigned_short,std::char_traits<unsigned_short>_>_>
                ::vftable;
    }
    *param_1 = (longlong)puVar2;
    if (bVar4) {
      std::_Locinfo::~_Locinfo(local_78);
    }
  }
  return 4;
}

