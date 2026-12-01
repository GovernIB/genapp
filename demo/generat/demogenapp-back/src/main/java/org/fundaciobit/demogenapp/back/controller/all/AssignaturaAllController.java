package org.fundaciobit.demogenapp.back.controller.all;

import java.util.List;
import java.util.Map;

import javax.ejb.EJB;
import javax.servlet.http.HttpServletRequest;

import org.fundaciobit.demogenapp.back.controller.webdb.AssignaturaController;
import org.fundaciobit.demogenapp.back.form.webdb.AssignaturaFilterForm;
import org.fundaciobit.demogenapp.back.form.webdb.AssignaturaForm;
import org.fundaciobit.demogenapp.back.utils.Tab;
import org.fundaciobit.demogenapp.logic.AssignaturaRunAsUserLogicaService;
import org.fundaciobit.demogenapp.model.entity.Assignatura;
import org.fundaciobit.demogenapp.model.fields.AssignaturaFields;
import org.fundaciobit.demogenapp.persistence.AssignaturaJPA;
import org.fundaciobit.genapp.common.i18n.I18NException;
import org.fundaciobit.genapp.common.query.Field;
import org.fundaciobit.genapp.common.web.HtmlUtils;
import org.fundaciobit.genapp.common.web.form.AdditionalButton;
import org.fundaciobit.genapp.common.web.form.AdditionalButtonStyle;
import org.fundaciobit.genapp.common.web.menuoptions.MenuOption;
import org.fundaciobit.genapp.common.web.tiles.Tile;
import org.fundaciobit.genapp.common.web.tiles.TileAttribute;
import org.fundaciobit.genapp.common.web.tiles.TileType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.servlet.ModelAndView;

/**
 * 
 * @author anadal
 * 
 * 5 nov 2025 10:57:58
 * 1 dic 2026 11:12:57
 */
@MenuOption(
        labelCode = "assignatura.assignatura.plural",
        order = 50,
        group = Tab.MENU_PUBLIC_AND_COMMON,
        addSeparatorBefore = true)
@Controller
@RequestMapping(value = "/public/assignatura")
@SessionAttributes(types = { AssignaturaForm.class, AssignaturaFilterForm.class })
@Tile(
        name = "assignaturaFormPublic",
        contentJsp = "/WEB-INF/jsp/webdb/assignaturaForm.jsp",
        extendsTile = Tab.MENU_PUBLIC_AND_COMMON,
        type = TileType.WEBDB_FORM,
        attributes = { @TileAttribute(name = "titol", value = "assignatura.assignatura") })
@Tile(
        name = "assignaturaListPublic",
        contentJsp = "/WEB-INF/jsp/webdb/assignaturaList.jsp",
        extendsTile = Tab.MENU_PUBLIC_AND_COMMON,
        type = TileType.WEBDB_LIST,
        attributes = { @TileAttribute(name = "titol", value = "assignatura.assignatura") })
public class AssignaturaAllController extends AssignaturaController {

    // Delegat (EJB) que executa la crida a l'EJB simulant el rol DEM_USER (@RunAs)
    @EJB(mappedName = AssignaturaRunAsUserLogicaService.JNDI_NAME)
    protected AssignaturaRunAsUserLogicaService assignaturaRunAsUserEjb;

    /**
     * 
     */
    @Override
    public AssignaturaFilterForm getAssignaturaFilterForm(Integer pagina, ModelAndView mav, HttpServletRequest request)
            throws I18NException {
        AssignaturaFilterForm assignaturaFilterForm = super.getAssignaturaFilterForm(pagina, mav, request);

        HtmlUtils.saveMessageInfo(request, "Exemple de gestió tota encapsulada en un Controller");

        if (assignaturaFilterForm.isNou()) {
            // Ocultar botó d'edició d'assignatura
            assignaturaFilterForm.setEditButtonVisible(false);
            // Ocultar botó de visualització d'assignatura
            assignaturaFilterForm.setViewButtonVisible(true);
            // Ocultar botó de borrat d'assignatura 
            assignaturaFilterForm.setDeleteButtonVisible(false);
            // Ocultar boto de creació de Nova Assignatura  
            assignaturaFilterForm.setAddButtonVisible(false);
            // Ocultar boto de borrat d'assignatures seleccionades
            assignaturaFilterForm.setDeleteSelectedButtonVisible(false);
            // Ocultar CheckBox de selecció múltiple d'assignatures
            assignaturaFilterForm.setVisibleMultipleSelection(false);
            // Afegir filtre per CREDITS
            List<Field<?>> defaultFilters = assignaturaFilterForm.getDefaultFilterByFields();
            defaultFilters.add(AssignaturaFields.CREDITS);
            assignaturaFilterForm.setFilterByFields(defaultFilters);

            // Afegir Accions a cada fila (additionabuttonsForEachIntem)

            //  type, icon
            Map<AdditionalButtonStyle, String> botonsDeAccions1 = Map.of(

                    // btn-primary
                    AdditionalButtonStyle.PRIMARY, "fas fa-star",
                    // "btn-secondary"
                    AdditionalButtonStyle.SECONDARY, "fas fa-star-of-life",
                    // "btn-success"
                    AdditionalButtonStyle.SUCCESS, "fas fa-check-square",
                    // ("btn-danger")
                    AdditionalButtonStyle.DANGER, "fas fa-radiation");
            Map<AdditionalButtonStyle, String> botonsDeAccions2 = Map.of(
                    // ("btn-warning")
                    AdditionalButtonStyle.WARNING, "fas fa-exclamation-triangle",
                    // ("btn-info")
                    AdditionalButtonStyle.INFO, "fas fa-info-circle",
                    // ("btn-light")
                    AdditionalButtonStyle.LIGHT, "fas fa-lightbulb",
                    // ("btn-dark")
                    AdditionalButtonStyle.DARK, "fas fa-moon");

            // String icon, String codeText, String link, AdditionalButtonStyle style
            botonsDeAccions1.forEach((style, icon) -> {
                String link = "javascript:alert('Exemple de Boto addAdditionalButtonForEachItem (AdditionalButtonStyle."
                        + style.name() + ")');";
                assignaturaFilterForm.addAdditionalButtonForEachItem(new AdditionalButton(icon,
                        "=Botó addAdditionalButtonForEachItem (" + style.name() + ")", link, style));
            });

            // Afegir botons addicional a la part superior de la llista
            botonsDeAccions2.forEach((style, icon) -> {

                String link = "javascript:alert('Exemple de Boto addAdditionalButton (AdditionalButtonStyle."
                        + style.name() + ")');";
                assignaturaFilterForm.addAdditionalButton(
                        new AdditionalButton(icon, "=Botó addAdditionalButton (" + style.name() + ")", link, style));
            });

            // Botoneta de tipus 
            assignaturaFilterForm.setActionsRenderer(AssignaturaFilterForm.ACTIONS_RENDERER_DROPDOWN_BUTTON);

        }

        return assignaturaFilterForm;
    }

    @Override
    public AssignaturaJPA findByPrimaryKey(HttpServletRequest request, java.lang.Long assignaturaID)
            throws I18NException {
        // La crida passa per l'EJB delegat, per tant s'aplica @RunAs(DEM_USER)
        return assignaturaRunAsUserEjb.findByPrimaryKey(assignaturaID);
    }

    @Override
    public void postList(HttpServletRequest request, ModelAndView mav, AssignaturaFilterForm filterForm,
            List<Assignatura> list) throws I18NException {

        super.postList(request, mav, filterForm, list);

        AdditionalButtonStyle[] styles = AdditionalButtonStyle.values();

        int i = 0;

        for (Assignatura assignatura : list) {

            AdditionalButtonStyle style = styles[i % styles.length];

            filterForm.addAdditionalInfoForActionsRendererByPK(assignatura.getAssignaturaID(), style.getStyle());
            i++;

        }

    }

    @Override
    public boolean isActiveFormNew() {
        return false;
    }

    @Override
    public boolean isActiveFormEdit() {
        return false;
    }

    @Override
    public boolean isActiveDelete() {
        return false;
    }

    @Override
    public boolean isActiveFormView() {
        return true;
    }

}
